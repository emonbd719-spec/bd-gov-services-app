package com.example.ui

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.R
import com.example.data.GovService
import com.example.data.ServiceCategory
import com.example.ui.components.AdBannerSlot
import com.example.ui.components.CivicHeroBanner
import com.example.ui.components.ComplianceFooter
import com.example.ui.components.EmptyServicesState
import com.example.ui.components.PolicyComplianceDialog
import com.example.ui.components.PolicyTab
import com.example.ui.components.ServiceCard
import com.example.ui.components.StickyDirectoryHeader
import com.example.ui.components.UserGuideSection
import kotlinx.coroutines.launch

@Composable
fun DirectoryScreen(
  viewModel: DirectoryViewModel = viewModel()
) {
  val uiState by viewModel.uiState.collectAsStateWithLifecycle()
  val context = LocalContext.current
  val snackbarHostState = remember { SnackbarHostState() }
  val scope = rememberCoroutineScope()
  val linkErrorText = stringResource(R.string.open_link_error)

  var activePolicyTab by remember { mutableStateOf<PolicyTab?>(null) }

  val openServiceUrl: (GovService) -> Unit = { service ->
    try {
      val intent = Intent(Intent.ACTION_VIEW, Uri.parse(service.url)).apply {
        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
      }
      context.startActivity(intent)
    } catch (_: ActivityNotFoundException) {
      scope.launch {
        snackbarHostState.showSnackbar(linkErrorText)
      }
    }
  }

  Scaffold(
    modifier = Modifier.fillMaxSize(),
    containerColor = MaterialTheme.colorScheme.background,
    contentWindowInsets = WindowInsets(0, 0, 0, 0),
    snackbarHost = {
      SnackbarHost(
        hostState = snackbarHostState,
        modifier = Modifier.padding(WindowInsets.navigationBars.asPaddingValues())
      )
    }
  ) { innerPadding ->
    Column(
      modifier = Modifier
        .fillMaxSize()
        .padding(innerPadding)
    ) {
      StickyDirectoryHeader(
        searchQuery = uiState.searchQuery,
        onSearchQueryChanged = viewModel::onSearchQueryChanged,
        selectedCategory = uiState.selectedCategory,
        onCategorySelected = viewModel::onCategorySelected,
        categoryCounts = uiState.categoryCounts,
        onOpenPolicyClick = { activePolicyTab = PolicyTab.PRIVACY }
      )

      BoxWithConstraints(
        modifier = Modifier
          .fillMaxSize()
          .weight(1f),
        contentAlignment = Alignment.TopCenter
      ) {
        val columns = when {
          maxWidth >= 960.dp -> 3
          maxWidth >= 600.dp -> 2
          else -> 1
        }
        val navBottomPadding = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()

        LazyVerticalGrid(
          columns = GridCells.Fixed(columns),
          modifier = Modifier
            .widthIn(max = 1200.dp)
            .fillMaxSize()
            .testTag("services_grid"),
          contentPadding = PaddingValues(
            start = 16.dp,
            end = 16.dp,
            top = 14.dp,
            bottom = 24.dp + navBottomPadding
          ),
          horizontalArrangement = Arrangement.spacedBy(12.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
          // Top AdMob / AdSense Banner Container (right below sticky category tabs)
          item(
            key = "top_ad_banner",
            span = { GridItemSpan(maxLineSpan) }
          ) {
            AdBannerSlot(
              label = stringResource(R.string.ad_banner_top_label),
              tag = "top_ad_banner"
            )
          }

          // Hero Banner when viewing All with no active search query
          if (uiState.selectedCategory == ServiceCategory.ALL && uiState.searchQuery.isBlank()) {
            item(
              key = "civic_hero_banner",
              span = { GridItemSpan(maxLineSpan) }
            ) {
              CivicHeroBanner(
                totalServices = uiState.totalCount,
                favoritesCount = uiState.favoriteIds.size
              )
            }
          }

          // Section Result Summary Header
          item(
            key = "results_summary",
            span = { GridItemSpan(maxLineSpan) }
          ) {
            Row(
              modifier = Modifier
                .fillMaxWidth()
                .padding(top = 2.dp, bottom = 2.dp),
              horizontalArrangement = Arrangement.SpaceBetween,
              verticalAlignment = Alignment.CenterVertically
            ) {
              Text(
                text = uiState.selectedCategory.labelBn,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
              )
              Text(
                text = "${uiState.filteredServices.size}টি সেবা",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary
              )
            }
          }

          // Empty State or Service Cards
          if (uiState.filteredServices.isEmpty()) {
            item(
              key = "empty_state",
              span = { GridItemSpan(maxLineSpan) }
            ) {
              EmptyServicesState(
                isFavoritesTab = uiState.selectedCategory == ServiceCategory.FAVORITES
              )
            }
          } else {
            items(
              items = uiState.filteredServices,
              key = { it.id }
            ) { service ->
              ServiceCard(
                service = service,
                isFavorite = uiState.favoriteIds.contains(service.id),
                onOpenClick = openServiceUrl,
                onToggleFavorite = viewModel::onToggleFavorite
              )
            }
          }

          // Rich Informational Guide Section
          item(
            key = "user_guide",
            span = { GridItemSpan(maxLineSpan) }
          ) {
            UserGuideSection(modifier = Modifier.padding(top = 6.dp))
          }

          // Bottom AdMob / AdSense Banner Container (above footer)
          item(
            key = "bottom_ad_banner",
            span = { GridItemSpan(maxLineSpan) }
          ) {
            AdBannerSlot(
              label = stringResource(R.string.ad_banner_bottom_label),
              tag = "bottom_ad_banner"
            )
          }

          // Play Store Compliance Footer
          item(
            key = "compliance_footer",
            span = { GridItemSpan(maxLineSpan) }
          ) {
            ComplianceFooter(
              onPrivacyPolicyClick = { activePolicyTab = PolicyTab.PRIVACY },
              onDisclaimerClick = { activePolicyTab = PolicyTab.DISCLAIMER }
            )
          }
        }
      }
    }
  }

  activePolicyTab?.let { tab ->
    PolicyComplianceDialog(
      initialTab = tab,
      onDismiss = { activePolicyTab = null }
    )
  }
}
