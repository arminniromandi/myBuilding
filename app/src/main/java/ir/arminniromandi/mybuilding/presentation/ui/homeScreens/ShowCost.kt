package ir.arminniromandi.mybuilding.presentation.ui.homeScreens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.ReceiptLong
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import ir.arminniromandi.mybuilding.data.local.dataBase.dataModel.BuildingTable.CostInMonth
import ir.arminniromandi.mybuilding.data.local.dataBase.dataModel.BuildingTable.Relationship.CostForUnitDetails
import ir.arminniromandi.mybuilding.presentation.navigation.Screens.HomeScreens
import ir.arminniromandi.mybuilding.presentation.viewModel.home.ShowCostViewModel
import ir.arminniromandi.mybuilding.utils.date.Conststanse.IntFormat

private val SmoothEaseOut = CubicBezierEasing(0.22f, 1f, 0.36f, 1f)

private fun formatToman(amount: Int): String =
    if (amount == 0) "۰" else "${IntFormat.format(amount)}"

@Composable
fun ShowCost(
    navigate: NavHostController,
    viewModel: ShowCostViewModel = hiltViewModel()
) {
    val costPerUnit by viewModel.costPerUnit.collectAsState()
    val mouths by viewModel.mounths.collectAsState()
    val showDialog by viewModel.showExposeDialog.collectAsState()
    val isOnAllCostShow by viewModel.isOnAllCostShow.collectAsState()
    val detailsInMouth by viewModel.monthDetails.collectAsState()
    var clickedMouthId by remember { mutableIntStateOf(0) }

    LaunchedEffect(Unit) {
        viewModel.getMonths()
    }

    LaunchedEffect(Unit, clickedMouthId) {
        viewModel.getCostPerUnitWithMounth(clickedMouthId)
    }

    BackHandler(enabled = isOnAllCostShow) {
        viewModel.changeisOnAllCostShow(false)
    }

    if (showDialog) {
        detailsInMouth?.let { details ->
            MonthDetailsDialog(
                details = details,
                onDismiss = viewModel::closeDialogState
            )
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
    ) {
        // Top Header Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.weight(1f)
            ) {
                IconButton(
                    onClick = {
                        if (!isOnAllCostShow) {
                            navigate.navigate(HomeScreens.Home.screenName)
                        } else {
                            viewModel.changeisOnAllCostShow(false)
                        }
                    },
                    modifier = Modifier.size(48.dp)
                ) {
                    Icon(
                        imageVector = if (!isOnAllCostShow) {
                            Icons.Outlined.Home
                        } else {
                            Icons.AutoMirrored.Rounded.ArrowBack
                        },
                        contentDescription = if (!isOnAllCostShow) "بازگشت به خانه" else "بازگشت به لیست ماه‌ها",
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = if (!isOnAllCostShow) "تمامی شارژها" else "جزئیات شارژ واحدها",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = if (!isOnAllCostShow) {
                            "ماه مورد نظر را انتخاب کنید"
                        } else {
                            "وضعیت پرداخت هر واحد را ثبت کنید"
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            if (isOnAllCostShow) {
                FilledTonalButton(
                    onClick = { viewModel.showDialog(clickedMouthId) },
                    modifier = Modifier.defaultMinSize(minWidth = 48.dp, minHeight = 48.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.ReceiptLong,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = "ریز هزینه",
                        style = MaterialTheme.typography.labelLarge,
                        modifier = Modifier.padding(start = 6.dp)
                    )
                }
            }
        }

        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

        AnimatedContent(
            targetState = isOnAllCostShow,
            modifier = Modifier.fillMaxSize(),
            transitionSpec = {
                fadeIn(tween(240, easing = SmoothEaseOut)) togetherWith
                    fadeOut(tween(160))
            },
            label = "costViewTransition"
        ) { showingUnits ->
            if (showingUnits) {
                ShowCostByMouth(
                    cost = costPerUnit,
                    viewModel = viewModel
                )
            } else {
                MonthsGrid(
                    months = mouths,
                    onMonthClick = { monthId ->
                        clickedMouthId = monthId
                        viewModel.changeisOnAllCostShow(true)
                    },
                    onAddChargeClick = {
                        navigate.navigate(HomeScreens.Add.screenName)
                    }
                )
            }
        }
    }
}

@Composable
private fun MonthsGrid(
    months: List<CostInMonth>,
    onMonthClick: (Int) -> Unit,
    onAddChargeClick: () -> Unit
) {
    if (months.isEmpty()) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.ReceiptLong,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(40.dp)
                    )
                    Text(
                        text = "هنوز شارژی محاسبه نشده است",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = "برای محاسبه و ثبت اولین شارژ ماهانه ساختمان، دکمه زیر را لمس کنید.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                    Button(
                        onClick = onAddChargeClick,
                        modifier = Modifier.defaultMinSize(minHeight = 48.dp),
                        shape = RoundedCornerShape(12.dp),
                        elevation = ButtonDefaults.buttonElevation(0.dp, 0.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Add,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = "محاسبه شارژ جدید",
                            style = MaterialTheme.typography.labelLarge,
                            modifier = Modifier.padding(start = 6.dp)
                        )
                    }
                }
            }
        }
        return
    }

    val gridState = rememberLazyGridState()
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        state = gridState,
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(
            items = months,
            key = { it.C_MonthId }
        ) { month ->
            Surface(
                onClick = { onMonthClick(month.C_MonthId) },
                modifier = Modifier
                    .fillMaxWidth()
                    .defaultMinSize(minHeight = 112.dp),
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.primaryContainer
                    ) {
                        Text(
                            text = month.CostInMounthAndYear,
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            text = "${formatToman(month.sumOfAll)} تومان",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "مشاهده واحدها",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ShowCostByMouth(
    cost: List<CostForUnitDetails>,
    viewModel: ShowCostViewModel
) {
    val paidCount = cost.count { it.costForUnit.isPaid }

    Column(modifier = Modifier.fillMaxSize()) {
        // Summary strip
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            shape = RoundedCornerShape(12.dp),
            color = MaterialTheme.colorScheme.surfaceContainerLow,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "تعداد کل: ${cost.size} واحد",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "پرداخت شده: $paidCount از ${cost.size}",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.secondary
                )
            }
        }

        if (cost.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "اطلاعاتی برای این ماه یافت نشد.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                itemsIndexed(
                    items = cost,
                    key = { _, item -> item.costForUnit.C_id }
                ) { index, item ->
                    CostItems(item, index + 1, viewModel)
                }
            }
        }
    }
}

@Composable
private fun CostItems(
    data: CostForUnitDetails,
    index: Int,
    viewModel: ShowCostViewModel
) {
    val cost = formatToman(data.costForUnit.C_Cost)
    val unitNumber = data.unit.U_Number.takeIf { it > 0 } ?: index
    val isPaid = data.costForUnit.isPaid

    val borderColor by animateColorAsState(
        targetValue = if (isPaid) {
            MaterialTheme.colorScheme.secondary.copy(alpha = 0.45f)
        } else {
            MaterialTheme.colorScheme.outlineVariant
        },
        animationSpec = tween(durationMillis = 200, easing = SmoothEaseOut),
        label = "costItemBorder"
    )

    val badgeContainer by animateColorAsState(
        targetValue = if (isPaid) {
            MaterialTheme.colorScheme.secondaryContainer
        } else {
            MaterialTheme.colorScheme.surfaceVariant
        },
        animationSpec = tween(durationMillis = 200, easing = SmoothEaseOut),
        label = "costItemBadge"
    )

    val badgeContent by animateColorAsState(
        targetValue = if (isPaid) {
            MaterialTheme.colorScheme.onSecondaryContainer
        } else {
            MaterialTheme.colorScheme.onSurfaceVariant
        },
        animationSpec = tween(durationMillis = 200, easing = SmoothEaseOut),
        label = "costItemBadgeContent"
    )

    Surface(
        onClick = {
            viewModel.changePaidState(data.costForUnit.copy(isPaid = !isPaid))
        },
        modifier = Modifier
            .fillMaxWidth()
            .defaultMinSize(minHeight = 68.dp),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, borderColor)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(badgeContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = unitNumber.toString(),
                        style = MaterialTheme.typography.titleMedium,
                        color = badgeContent
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = "واحد $unitNumber",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = if (isPaid) "پرداخت شده" else "در انتظار پرداخت",
                        style = MaterialTheme.typography.bodySmall,
                        color = if (isPaid) {
                            MaterialTheme.colorScheme.secondary
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        }
                    )
                }
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "$cost تومان",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Checkbox(
                    checked = isPaid,
                    onCheckedChange = { checked ->
                        viewModel.changePaidState(data.costForUnit.copy(isPaid = checked))
                    },
                    colors = CheckboxDefaults.colors(
                        checkedColor = MaterialTheme.colorScheme.secondary,
                        uncheckedColor = MaterialTheme.colorScheme.outline,
                        checkmarkColor = MaterialTheme.colorScheme.onSecondary
                    ),
                    modifier = Modifier.size(48.dp)
                )
            }
        }
    }
}

@Composable
private fun MonthDetailsDialog(
    details: CostInMonth,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        shape = RoundedCornerShape(24.dp),
        containerColor = MaterialTheme.colorScheme.surface,
        tonalElevation = 0.dp,
        title = {
            Text(
                text = "ریز هزینه‌های ${details.CostInMounthAndYear}",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
        },
        text = {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    CostDetailRow(
                        label = "هزینه آب",
                        value = "${formatToman(details.costWater)} تومان"
                    )
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    CostDetailRow(
                        label = "هزینه‌های مشترک",
                        value = "${formatToman(details.cost)} تومان"
                    )
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    CostDetailRow(
                        label = "جمع کل ماه",
                        value = "${formatToman(details.sumOfAll)} تومان",
                        emphasize = true
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = onDismiss,
                modifier = Modifier.defaultMinSize(minWidth = 48.dp, minHeight = 48.dp),
                shape = RoundedCornerShape(12.dp),
                elevation = ButtonDefaults.buttonElevation(0.dp, 0.dp)
            ) {
                Text(
                    text = "بستن",
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    )
}

@Composable
private fun CostDetailRow(
    label: String,
    value: String,
    emphasize: Boolean = false
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = if (emphasize) {
                MaterialTheme.typography.titleMedium
            } else {
                MaterialTheme.typography.titleSmall
            },
            color = if (emphasize) {
                MaterialTheme.colorScheme.primary
            } else {
                MaterialTheme.colorScheme.onSurface
            }
        )
    }
}
