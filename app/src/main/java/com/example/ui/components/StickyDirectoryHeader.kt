package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Apps
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DirectionsTransit
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FlightTakeoff
import androidx.compose.material.icons.filled.Landscape
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.Policy
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.ServiceCategory
import com.example.ui.theme.BdCrimson
import com.example.ui.theme.BdGreenDeep
import com.example.ui.theme.BdGreenPrimary

@Composable
fun StickyDirectoryHeader(
  searchQuery: String,
  onSearchQueryChanged: (String) -> Unit,
  selectedCategory: ServiceCategory,
  onCategorySelected: (ServiceCategory) -> Unit,
  categoryCounts: Map<ServiceCategory, Int>,
  onOpenPolicyClick: () -> Unit,
  modifier: Modifier = Modifier
) {
  val focusManager = LocalFocusManager.current

  Column(
    modifier = modifier
      .fillMaxWidth()
      .background(
        brush = Brush.verticalGradient(
          colors = listOf(BdGreenDeep, BdGreenPrimary)
        )
      )
      .statusBarsPadding()
      .padding(bottom = 12.dp)
  ) {
    // Top Branding Bar
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .padding(start = 16.dp, end = 8.dp, top = 12.dp, bottom = 10.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.SpaceBetween
    ) {
      Row(
        modifier = Modifier.weight(1f),
        verticalAlignment = Alignment.CenterVertically
      ) {
        // Bangladesh Flag Circle Emblem
        Box(
          modifier = Modifier
            .size(40.dp)
            .clip(CircleShape)
            .background(Color(0xFF00563F))
            .border(1.5.dp, Color.White.copy(alpha = 0.35f), CircleShape),
          contentAlignment = Alignment.Center
        ) {
          Box(
            modifier = Modifier
              .size(20.dp)
              .clip(CircleShape)
              .background(BdCrimson)
          )
        }
        Spacer(modifier = Modifier.width(12.dp))
        Column {
          Text(
            text = stringResource(R.string.app_full_title),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
          )
          Text(
            text = stringResource(R.string.app_subtitle),
            style = MaterialTheme.typography.bodySmall,
            color = Color.White.copy(alpha = 0.85f),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
          )
        }
      }

      IconButton(
        onClick = onOpenPolicyClick,
        modifier = Modifier
          .minimumInteractiveComponentSize()
          .testTag("header_policy_button")
      ) {
        Icon(
          imageVector = Icons.Filled.Policy,
          contentDescription = stringResource(R.string.privacy_policy_title),
          tint = Color.White
        )
      }
    }

    // Instant Search Input
    Surface(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 16.dp)
        .height(48.dp),
      shape = RoundedCornerShape(14.dp),
      color = MaterialTheme.colorScheme.surface,
      shadowElevation = 2.dp
    ) {
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .padding(horizontal = 12.dp),
        verticalAlignment = Alignment.CenterVertically
      ) {
        Icon(
          imageVector = Icons.Filled.Search,
          contentDescription = null,
          tint = BdGreenPrimary,
          modifier = Modifier.size(20.dp)
        )
        Spacer(modifier = Modifier.width(10.dp))
        Box(
          modifier = Modifier.weight(1f),
          contentAlignment = Alignment.CenterStart
        ) {
          if (searchQuery.isEmpty()) {
            Text(
              text = stringResource(R.string.search_placeholder),
              style = MaterialTheme.typography.bodyMedium,
              color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.75f),
              maxLines = 1,
              overflow = TextOverflow.Ellipsis
            )
          }
          BasicTextField(
            value = searchQuery,
            onValueChange = onSearchQueryChanged,
            singleLine = true,
            textStyle = MaterialTheme.typography.bodyLarge.copy(
              color = MaterialTheme.colorScheme.onSurface
            ),
            cursorBrush = SolidColor(BdGreenPrimary),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
            keyboardActions = KeyboardActions(onSearch = { focusManager.clearFocus() }),
            modifier = Modifier
              .fillMaxWidth()
              .testTag("search_input")
          )
        }
        AnimatedVisibility(visible = searchQuery.isNotEmpty()) {
          IconButton(
            onClick = { onSearchQueryChanged("") },
            modifier = Modifier
              .size(40.dp)
              .testTag("clear_search_button")
          ) {
            Icon(
              imageVector = Icons.Filled.Close,
              contentDescription = stringResource(R.string.clear_search),
              tint = MaterialTheme.colorScheme.onSurfaceVariant,
              modifier = Modifier.size(18.dp)
            )
          }
        }
      }
    }

    Spacer(modifier = Modifier.height(12.dp))

    // Horizontal Scrollable Category Filter Tabs
    LazyRow(
      contentPadding = PaddingValues(horizontal = 16.dp),
      horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
      items(
        items = ServiceCategory.entries,
        key = { it.id }
      ) { category ->
        val isSelected = category == selectedCategory
        val count = categoryCounts[category] ?: 0
        CategoryFilterPill(
          category = category,
          count = count,
          isSelected = isSelected,
          onClick = { onCategorySelected(category) }
        )
      }
    }
  }
}

@Composable
private fun CategoryFilterPill(
  category: ServiceCategory,
  count: Int,
  isSelected: Boolean,
  onClick: () -> Unit
) {
  val containerColor = when {
    isSelected && category == ServiceCategory.FAVORITES -> BdCrimson
    isSelected -> Color.White
    else -> Color.White.copy(alpha = 0.14f)
  }
  val contentColor = when {
    isSelected && category == ServiceCategory.FAVORITES -> Color.White
    isSelected -> BdGreenDeep
    else -> Color.White
  }
  val borderColor = if (isSelected) Color.Transparent else Color.White.copy(alpha = 0.25f)

  val label = if (category == ServiceCategory.ALL || category == ServiceCategory.FAVORITES) {
    "${category.labelBn} ($count)"
  } else {
    category.labelBn
  }

  Row(
    modifier = Modifier
      .height(40.dp)
      .clip(RoundedCornerShape(20.dp))
      .background(containerColor)
      .border(1.dp, borderColor, RoundedCornerShape(20.dp))
      .clickable(onClick = onClick)
      .padding(horizontal = 14.dp)
      .testTag("category_tab_${category.id}"),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.spacedBy(6.dp)
  ) {
    Icon(
      imageVector = categoryIcon(category),
      contentDescription = null,
      tint = if (!isSelected && category == ServiceCategory.FAVORITES) Color(0xFFFFB3BC) else contentColor,
      modifier = Modifier.size(16.dp)
    )
    Text(
      text = label,
      style = MaterialTheme.typography.labelLarge,
      fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
      color = contentColor,
      maxLines = 1
    )
  }
}

fun categoryIcon(category: ServiceCategory): ImageVector = when (category) {
  ServiceCategory.ALL -> Icons.Filled.Apps
  ServiceCategory.FAVORITES -> Icons.Filled.Favorite
  ServiceCategory.IDENTITY -> Icons.Filled.Badge
  ServiceCategory.PASSPORT -> Icons.Filled.FlightTakeoff
  ServiceCategory.LAND_TAX -> Icons.Filled.Landscape
  ServiceCategory.EDUCATION_JOBS -> Icons.Filled.School
  ServiceCategory.TRANSPORT -> Icons.Filled.DirectionsTransit
  ServiceCategory.UTILITY -> Icons.Filled.Bolt
  ServiceCategory.AGRI_HEALTH -> Icons.Filled.LocalHospital
}
