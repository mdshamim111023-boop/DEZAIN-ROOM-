package com.example.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.ElectricBolt
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.ReceiptLong
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material.icons.outlined.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.CategoryItem
import com.example.model.defaultCategories
import com.example.ui.theme.AccentPurple
import com.example.ui.theme.DarkGreen
import com.example.ui.theme.LightGrayBackground
import com.example.ui.theme.LightGreen
import com.example.ui.theme.Slate100
import com.example.ui.theme.Slate200
import com.example.ui.theme.Slate400
import com.example.ui.theme.Slate700
import com.example.ui.theme.Slate800
import com.example.ui.theme.SurfaceWhite
import kotlinx.coroutines.launch

enum class DezainTab {
  HOME, ORDERS, WISHLIST, ACCOUNT
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
  modifier: Modifier = Modifier,
  categories: List<CategoryItem> = defaultCategories
) {
  var searchQuery by remember { mutableStateOf("") }
  var selectedCategory by remember { mutableStateOf<CategoryItem?>(null) }
  var showNotifications by remember { mutableStateOf(false) }
  var showProfile by remember { mutableStateOf(false) }
  var currentTab by remember { mutableStateOf(DezainTab.HOME) }

  val snackbarHostState = remember { SnackbarHostState() }
  val scope = rememberCoroutineScope()

  val filteredCategories by remember(searchQuery, categories) {
    derivedStateOf {
      if (searchQuery.isBlank()) {
        categories
      } else {
        val query = searchQuery.trim().lowercase()
        categories.filter { item ->
          item.name.lowercase().contains(query) ||
            item.description.lowercase().contains(query) ||
            item.tags.any { it.lowercase().contains(query) }
        }
      }
    }
  }

  Scaffold(
    modifier = modifier.fillMaxSize(),
    containerColor = LightGrayBackground,
    snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
    bottomBar = {
      // Natural Tones Bottom Navigation Bar
      NaturalTonesBottomNav(
        currentTab = currentTab,
        onTabSelected = { tab ->
          currentTab = tab
          when (tab) {
            DezainTab.HOME -> {}
            DezainTab.ORDERS -> {
              scope.launch {
                snackbarHostState.showSnackbar(
                  message = "Orders: You have no pending design revisions.",
                  duration = SnackbarDuration.Short
                )
              }
            }
            DezainTab.WISHLIST -> {
              scope.launch {
                snackbarHostState.showSnackbar(
                  message = "Wishlist: Save your favorite packages for quick access.",
                  duration = SnackbarDuration.Short
                )
              }
            }
            DezainTab.ACCOUNT -> {
              showProfile = true
            }
          }
        }
      )
    }
  ) { paddingValues ->
    Box(
      modifier = Modifier
        .fillMaxSize()
        .padding(top = paddingValues.calculateTopPadding(), bottom = paddingValues.calculateBottomPadding()),
      contentAlignment = Alignment.TopCenter
    ) {
      Column(
        modifier = Modifier
          .fillMaxSize()
          .widthIn(max = 640.dp)
      ) {
        // 1. Natural Tones Dark Green Header (#006400)
        NaturalTonesHeader(
          onNotificationClick = { showNotifications = true },
          onProfileClick = { showProfile = true }
        )

        // 2 & 3. Main Body with Search Bar and 2-Column Grid
        LazyVerticalGrid(
          columns = GridCells.Fixed(2),
          modifier = Modifier
            .fillMaxSize()
            .testTag("category_grid"),
          contentPadding = PaddingValues(
            start = 16.dp,
            end = 16.dp,
            top = 16.dp,
            bottom = 20.dp
          ),
          horizontalArrangement = Arrangement.spacedBy(12.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
          // 2. Big Search Bar spanning both columns
          item(span = { GridItemSpan(2) }) {
            NaturalTonesSearchBar(
              query = searchQuery,
              onQueryChange = { searchQuery = it },
              onClearQuery = { searchQuery = "" }
            )
          }

          // Active filter indicator if searching
          if (searchQuery.isNotBlank()) {
            item(span = { GridItemSpan(2) }) {
              Row(
                modifier = Modifier
                  .fillMaxWidth()
                  .padding(horizontal = 4.dp, vertical = 2.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
              ) {
                Text(
                  text = "Results for \"$searchQuery\"",
                  fontSize = 13.sp,
                  fontWeight = FontWeight.Medium,
                  color = Slate700
                )
                Text(
                  text = "${filteredCategories.size} found",
                  fontSize = 12.sp,
                  fontWeight = FontWeight.Bold,
                  color = DarkGreen
                )
              }
            }
          }

          // 3 & 4. 2-column Grid of Category Cards
          if (filteredCategories.isEmpty()) {
            item(span = { GridItemSpan(2) }) {
              EmptySearchResult(
                query = searchQuery,
                onReset = { searchQuery = "" }
              )
            }
          } else {
            items(
              items = filteredCategories,
              key = { it.id }
            ) { category ->
              NaturalTonesCategoryCard(
                category = category,
                onClick = { selectedCategory = category }
              )
            }
          }
        }
      }
    }
  }

  // Category Detail Sheet
  selectedCategory?.let { category ->
    CategoryDetailSheet(
      category = category,
      onDismiss = { selectedCategory = null },
      onOrderPlaced = {
        selectedCategory = null
        scope.launch {
          snackbarHostState.showSnackbar(
            message = "Order initiated for ${category.name} (${category.price})!",
            actionLabel = "View",
            duration = SnackbarDuration.Short
          )
        }
      }
    )
  }

  // Notifications Dialog Sheet
  if (showNotifications) {
    NotificationSheet(onDismiss = { showNotifications = false })
  }

  // Profile Dialog Sheet
  if (showProfile) {
    ProfileSheet(onDismiss = { showProfile = false })
  }
}

/**
 * 1. Natural Tones Dark Green Header (#006400)
 * Centered, bigger custom logo flanked by circular notification and profile action buttons.
 */
@Composable
fun NaturalTonesHeader(
  onNotificationClick: () -> Unit,
  onProfileClick: () -> Unit,
  modifier: Modifier = Modifier
) {
  Surface(
    color = DarkGreen,
    modifier = modifier.fillMaxWidth(),
    shadowElevation = 4.dp
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(
          top = WindowInsets.statusBars.asPaddingValues().calculateTopPadding() + 6.dp,
          bottom = 12.dp,
          start = 16.dp,
          end = 16.dp
        ),
      horizontalAlignment = Alignment.CenterHorizontally
    ) {
      Box(
        modifier = Modifier
          .fillMaxWidth()
          .testTag("dezain_room_header"),
        contentAlignment = Alignment.Center
      ) {
        // Notification Bell on Left
        Box(
          modifier = Modifier
            .align(Alignment.CenterStart)
            .size(44.dp)
            .clip(CircleShape)
            .background(Color.White.copy(alpha = 0.12f))
            .clickable(onClick = onNotificationClick)
            .testTag("notification_bell_button"),
          contentAlignment = Alignment.Center
        ) {
          Icon(
            imageVector = Icons.Outlined.Notifications,
            contentDescription = "Notifications",
            tint = Color.White,
            modifier = Modifier.size(24.dp)
          )
        }

        // Centered & 2x Bigger Custom Logo with White Circular Background and 4px Border
        Surface(
          shape = CircleShape,
          color = Color.White,
          border = BorderStroke(4.dp, Color.White),
          shadowElevation = 6.dp,
          modifier = Modifier
            .size(120.dp)
            .testTag("app_title")
        ) {
          Box(
            modifier = Modifier
              .fillMaxSize()
              .background(Color.White),
            contentAlignment = Alignment.Center
          ) {
            Image(
              painter = painterResource(id = R.drawable.ic_dezain_logo),
              contentDescription = "DEZAIN ROOM",
              contentScale = ContentScale.Crop,
              modifier = Modifier
                .fillMaxSize()
                .clip(CircleShape)
                .testTag("custom_app_logo")
            )
          }
        }

        // Profile on Right
        Box(
          modifier = Modifier
            .align(Alignment.CenterEnd)
            .size(44.dp)
            .clip(CircleShape)
            .background(Color.White.copy(alpha = 0.20f))
            .clickable(onClick = onProfileClick)
            .testTag("profile_icon_button"),
          contentAlignment = Alignment.Center
        ) {
          Surface(
            shape = CircleShape,
            color = Color.Transparent,
            border = BorderStroke(2.dp, Color.White.copy(alpha = 0.35f)),
            modifier = Modifier.fillMaxSize()
          ) {
            Box(contentAlignment = Alignment.Center) {
              Icon(
                imageVector = Icons.Outlined.Person,
                contentDescription = "Profile",
                tint = Color.White,
                modifier = Modifier.size(22.dp)
              )
            }
          }
        }
      }
    }
  }
}

/**
 * 2. Natural Tones Search Bar
 * White background, rounded-2xl (16dp), border-slate-200, h-14 (56dp), shadow-sm
 */
@Composable
fun NaturalTonesSearchBar(
  query: String,
  onQueryChange: (String) -> Unit,
  onClearQuery: () -> Unit,
  modifier: Modifier = Modifier
) {
  Surface(
    modifier = modifier
      .fillMaxWidth()
      .height(56.dp)
      .shadow(
        elevation = 1.5.dp,
        shape = RoundedCornerShape(16.dp),
        clip = false
      ),
    shape = RoundedCornerShape(16.dp),
    color = SurfaceWhite,
    border = BorderStroke(1.dp, Slate200)
  ) {
    Row(
      modifier = Modifier
        .fillMaxSize()
        .padding(horizontal = 14.dp),
      verticalAlignment = Alignment.CenterVertically
    ) {
      Icon(
        imageVector = Icons.Default.Search,
        contentDescription = "Search",
        tint = Slate400,
        modifier = Modifier.size(22.dp)
      )
      Spacer(modifier = Modifier.width(10.dp))
      OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = Modifier
          .weight(1f)
          .testTag("search_bar_input"),
        placeholder = {
          Text(
            text = "Search jersey, logo, thumbnail...",
            color = Slate400,
            fontSize = 14.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
          )
        },
        trailingIcon = {
          AnimatedVisibility(
            visible = query.isNotEmpty(),
            enter = fadeIn(),
            exit = fadeOut()
          ) {
            IconButton(
              onClick = onClearQuery,
              modifier = Modifier.size(36.dp)
            ) {
              Icon(
                imageVector = Icons.Default.Close,
                contentDescription = "Clear search",
                tint = Slate400,
                modifier = Modifier.size(18.dp)
              )
            }
          }
        },
        singleLine = true,
        colors = OutlinedTextFieldDefaults.colors(
          focusedBorderColor = Color.Transparent,
          unfocusedBorderColor = Color.Transparent,
          focusedContainerColor = Color.Transparent,
          unfocusedContainerColor = Color.Transparent,
          focusedTextColor = Slate700,
          unfocusedTextColor = Slate700,
          cursorColor = DarkGreen
        )
      )
    }
  }
}

/**
 * 3 & 4. Natural Tones Category Card
 * White rounded-2xl card, border-slate-100, shadow-sm,
 * top-right pill badge in #32CD32 (Secondary Light Green),
 * center icon in #800080 (Accent Purple),
 * uppercase bold tracking-tight title in Slate800.
 */
@Composable
fun NaturalTonesCategoryCard(
  category: CategoryItem,
  onClick: () -> Unit,
  modifier: Modifier = Modifier
) {
  Card(
    onClick = onClick,
    modifier = modifier
      .fillMaxWidth()
      .height(148.dp)
      .testTag("category_card_${category.id}"),
    shape = RoundedCornerShape(16.dp),
    colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
    border = BorderStroke(1.dp, Slate100),
    elevation = CardDefaults.cardElevation(
      defaultElevation = 1.5.dp,
      pressedElevation = 4.dp
    )
  ) {
    Box(
      modifier = Modifier
        .fillMaxSize()
        .padding(8.dp)
    ) {
      // Top-Right Price Tag Pill Badge (bg-[#32CD32] rounded-full text-[10px] font-bold)
      Surface(
        color = LightGreen,
        shape = RoundedCornerShape(50),
        modifier = Modifier
          .align(Alignment.TopEnd)
          .testTag("price_tag_${category.id}")
      ) {
        Text(
          text = category.price,
          fontSize = 11.sp,
          fontWeight = FontWeight.Bold,
          color = Color.White,
          modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.5.dp)
        )
      }

      // Center: Accent Purple Icon + Uppercase Category Name
      Column(
        modifier = Modifier
          .fillMaxSize()
          .align(Alignment.Center)
          .padding(top = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
      ) {
        // Category Icon in Accent Purple (#800080)
        Icon(
          imageVector = category.icon,
          contentDescription = category.name,
          tint = AccentPurple,
          modifier = Modifier.size(38.dp)
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Uppercase Title (text-xs font-bold text-slate-800 uppercase tracking-tight)
        Text(
          text = category.name.uppercase(),
          fontSize = 12.sp,
          fontWeight = FontWeight.Bold,
          color = Slate800,
          letterSpacing = (-0.2).sp,
          textAlign = TextAlign.Center,
          maxLines = 1,
          overflow = TextOverflow.Ellipsis
        )
      }
    }
  }
}

/**
 * Natural Tones Bottom Navigation Bar
 * bg-white border-t border-slate-200 h-16 flex items-center justify-around
 */
@Composable
fun NaturalTonesBottomNav(
  currentTab: DezainTab,
  onTabSelected: (DezainTab) -> Unit,
  modifier: Modifier = Modifier
) {
  Surface(
    color = SurfaceWhite,
    border = BorderStroke(1.dp, Slate200),
    modifier = modifier.fillMaxWidth()
  ) {
    Row(
      modifier = Modifier
        .fillMaxWidth()
        .navigationBarsPadding()
        .height(64.dp),
      horizontalArrangement = Arrangement.SpaceAround,
      verticalAlignment = Alignment.CenterVertically
    ) {
      BottomNavItem(
        label = "HOME",
        icon = Icons.Filled.Home,
        selected = currentTab == DezainTab.HOME,
        onClick = { onTabSelected(DezainTab.HOME) }
      )
      BottomNavItem(
        label = "ORDERS",
        icon = Icons.Outlined.ReceiptLong,
        selected = currentTab == DezainTab.ORDERS,
        onClick = { onTabSelected(DezainTab.ORDERS) }
      )
      BottomNavItem(
        label = "WISHLIST",
        icon = Icons.Outlined.FavoriteBorder,
        selected = currentTab == DezainTab.WISHLIST,
        onClick = { onTabSelected(DezainTab.WISHLIST) }
      )
      BottomNavItem(
        label = "ACCOUNT",
        icon = Icons.Outlined.Tune,
        selected = currentTab == DezainTab.ACCOUNT,
        onClick = { onTabSelected(DezainTab.ACCOUNT) }
      )
    }
  }
}

@Composable
fun BottomNavItem(
  label: String,
  icon: ImageVector,
  selected: Boolean,
  onClick: () -> Unit
) {
  val activeColor = DarkGreen
  val inactiveColor = Slate400
  val color = if (selected) activeColor else inactiveColor

  Column(
    modifier = Modifier
      .clip(RoundedCornerShape(8.dp))
      .clickable(
        interactionSource = remember { MutableInteractionSource() },
        indication = null,
        onClick = onClick
      )
      .padding(horizontal = 14.dp, vertical = 6.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.Center
  ) {
    Icon(
      imageVector = icon,
      contentDescription = label,
      tint = color,
      modifier = Modifier.size(24.dp)
    )
    Spacer(modifier = Modifier.height(2.dp))
    Text(
      text = label,
      fontSize = 10.sp,
      fontWeight = FontWeight.Bold,
      color = color,
      letterSpacing = 0.3.sp
    )
  }
}

/**
 * Empty search results state
 */
@Composable
fun EmptySearchResult(
  query: String,
  onReset: () -> Unit,
  modifier: Modifier = Modifier
) {
  Card(
    modifier = modifier
      .fillMaxWidth()
      .padding(vertical = 24.dp),
    shape = RoundedCornerShape(16.dp),
    colors = CardDefaults.cardColors(containerColor = SurfaceWhite),
    border = BorderStroke(1.dp, Slate200),
    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(28.dp),
      horizontalAlignment = Alignment.CenterHorizontally
    ) {
      Box(
        modifier = Modifier
          .size(56.dp)
          .clip(CircleShape)
          .background(Slate100),
        contentAlignment = Alignment.Center
      ) {
        Icon(
          imageVector = Icons.Default.Search,
          contentDescription = null,
          tint = Slate400,
          modifier = Modifier.size(28.dp)
        )
      }
      Spacer(modifier = Modifier.height(14.dp))
      Text(
        text = "No design category found for \"$query\"",
        fontSize = 15.sp,
        fontWeight = FontWeight.SemiBold,
        color = Slate800,
        textAlign = TextAlign.Center
      )
      Spacer(modifier = Modifier.height(6.dp))
      Text(
        text = "Try searching for jersey, t-shirt, logo, banner, or thumbnail.",
        fontSize = 13.sp,
        color = Slate400,
        textAlign = TextAlign.Center
      )
      Spacer(modifier = Modifier.height(18.dp))
      Button(
        onClick = onReset,
        colors = ButtonDefaults.buttonColors(containerColor = DarkGreen),
        shape = RoundedCornerShape(12.dp)
      ) {
        Text("Clear Search", color = Color.White, fontWeight = FontWeight.Bold)
      }
    }
  }
}

/**
 * Category Detail Sheet shown on card tap
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoryDetailSheet(
  category: CategoryItem,
  onDismiss: () -> Unit,
  onOrderPlaced: () -> Unit
) {
  val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

  ModalBottomSheet(
    onDismissRequest = onDismiss,
    sheetState = sheetState,
    containerColor = SurfaceWhite,
    shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 24.dp)
        .padding(bottom = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding() + 24.dp)
    ) {
      // Header with icon, name, and price badge
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
      ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Box(
            modifier = Modifier
              .size(50.dp)
              .clip(CircleShape)
              .background(DarkGreen.copy(alpha = 0.1f)),
            contentAlignment = Alignment.Center
          ) {
            Icon(
              imageVector = category.icon,
              contentDescription = category.name,
              tint = AccentPurple,
              modifier = Modifier.size(28.dp)
            )
          }
          Spacer(modifier = Modifier.width(14.dp))
          Column {
            Text(
              text = category.name,
              fontSize = 20.sp,
              fontWeight = FontWeight.Bold,
              color = Slate800
            )
            Text(
              text = "Custom Design Package",
              fontSize = 13.sp,
              color = Slate400
            )
          }
        }

        Surface(
          color = LightGreen,
          shape = RoundedCornerShape(50)
        ) {
          Text(
            text = category.price,
            fontSize = 16.sp,
            fontWeight = FontWeight.Black,
            color = Color.White,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
          )
        }
      }

      Spacer(modifier = Modifier.height(18.dp))

      Text(
        text = category.description,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        color = Slate700
      )

      Spacer(modifier = Modifier.height(20.dp))

      // Inclusions / Perks
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .background(LightGrayBackground, RoundedCornerShape(12.dp))
          .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
      ) {
        PerkRow(text = "Turnaround: ${category.deliveryTime}")
        PerkRow(text = "High-Res Vector Source Files (AI, PSD, PNG, PDF)")
        PerkRow(text = "Unlimited Revisions until 100% satisfied")
        PerkRow(text = "Commercial Use & Print-Ready License included")
      }

      Spacer(modifier = Modifier.height(24.dp))

      // Order Action Button
      Button(
        onClick = onOrderPlaced,
        modifier = Modifier
          .fillMaxWidth()
          .height(52.dp)
          .testTag("order_button"),
        colors = ButtonDefaults.buttonColors(containerColor = DarkGreen),
        shape = RoundedCornerShape(14.dp)
      ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
          Icon(
            imageVector = Icons.Outlined.WorkspacePremium,
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.size(20.dp)
          )
          Spacer(modifier = Modifier.width(8.dp))
          Text(
            text = "Order Now • ${category.price}",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
          )
        }
      }
    }
  }
}

@Composable
fun PerkRow(text: String) {
  Row(verticalAlignment = Alignment.CenterVertically) {
    Icon(
      imageVector = Icons.Outlined.CheckCircle,
      contentDescription = null,
      tint = DarkGreen,
      modifier = Modifier.size(16.dp)
    )
    Spacer(modifier = Modifier.width(8.dp))
    Text(
      text = text,
      fontSize = 13.sp,
      fontWeight = FontWeight.Medium,
      color = Slate700
    )
  }
}

/**
 * Notifications Dialog Sheet
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationSheet(onDismiss: () -> Unit) {
  ModalBottomSheet(
    onDismissRequest = onDismiss,
    containerColor = SurfaceWhite,
    shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 24.dp)
        .padding(bottom = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding() + 24.dp)
    ) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
      ) {
        Text(
          text = "Notifications",
          fontSize = 20.sp,
          fontWeight = FontWeight.Bold,
          color = Slate800
        )
        Text(
          text = "2 New",
          fontSize = 12.sp,
          fontWeight = FontWeight.Bold,
          color = DarkGreen
        )
      }

      Spacer(modifier = Modifier.height(16.dp))

      NotificationItem(
        title = "Jersey Design Ready",
        time = "10m ago",
        message = "Draft v1 for Esports Kit is ready for your review."
      )

      Spacer(modifier = Modifier.height(10.dp))

      NotificationItem(
        title = "Welcome to DEZAIN ROOM",
        time = "1h ago",
        message = "Enjoy special launch pricing on all logo and thumbnail designs."
      )
    }
  }
}

@Composable
fun NotificationItem(title: String, time: String, message: String) {
  Surface(
    color = LightGrayBackground,
    shape = RoundedCornerShape(12.dp),
    border = BorderStroke(1.dp, Slate200),
    modifier = Modifier.fillMaxWidth()
  ) {
    Column(modifier = Modifier.padding(14.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
      ) {
        Text(
          text = title,
          fontSize = 14.sp,
          fontWeight = FontWeight.Bold,
          color = Slate800
        )
        Text(
          text = time,
          fontSize = 12.sp,
          color = Slate400
        )
      }
      Spacer(modifier = Modifier.height(4.dp))
      Text(
        text = message,
        fontSize = 13.sp,
        color = Slate700
      )
    }
  }
}

/**
 * Profile Dialog Sheet
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileSheet(onDismiss: () -> Unit) {
  ModalBottomSheet(
    onDismissRequest = onDismiss,
    containerColor = SurfaceWhite,
    shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 24.dp)
        .padding(bottom = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding() + 24.dp),
      horizontalAlignment = Alignment.CenterHorizontally
    ) {
      Surface(
        shape = CircleShape,
        color = Color.White,
        border = BorderStroke(4.dp, Color(0xFF006400)),
        shadowElevation = 6.dp,
        modifier = Modifier.size(96.dp)
      ) {
        Box(
          modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
          contentAlignment = Alignment.Center
        ) {
          Image(
            painter = painterResource(id = R.drawable.ic_dezain_logo),
            contentDescription = "DEZAIN ROOM",
            contentScale = ContentScale.Crop,
            modifier = Modifier
              .fillMaxSize()
              .clip(CircleShape)
          )
        }
      }

      Spacer(modifier = Modifier.height(12.dp))

      Text(
        text = "DEZAIN Member",
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
        color = Slate800
      )

      Text(
        text = "client@dezainroom.com",
        fontSize = 13.sp,
        color = Slate400
      )

      Spacer(modifier = Modifier.height(20.dp))

      Row(
        modifier = Modifier
          .fillMaxWidth()
          .background(LightGrayBackground, RoundedCornerShape(12.dp))
          .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceAround
      ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
          Text(text = "8", fontSize = 18.sp, fontWeight = FontWeight.Black, color = DarkGreen)
          Text(text = "Categories", fontSize = 12.sp, color = Slate400)
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
          Text(text = "24h", fontSize = 18.sp, fontWeight = FontWeight.Black, color = AccentPurple)
          Text(text = "Turnaround", fontSize = 12.sp, color = Slate400)
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
          Text(text = "100%", fontSize = 18.sp, fontWeight = FontWeight.Black, color = LightGreen)
          Text(text = "Satisfaction", fontSize = 12.sp, color = Slate400)
        }
      }

      Spacer(modifier = Modifier.height(20.dp))

      Button(
        onClick = onDismiss,
        modifier = Modifier.fillMaxWidth(),
        colors = ButtonDefaults.buttonColors(containerColor = DarkGreen),
        shape = RoundedCornerShape(12.dp)
      ) {
        Text("Close Profile", color = Color.White, fontWeight = FontWeight.Bold)
      }
    }
  }
}
