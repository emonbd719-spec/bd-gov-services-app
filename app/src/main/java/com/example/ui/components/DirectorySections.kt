package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AdsClick
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.PrivacyTip
import androidx.compose.material.icons.filled.SearchOff
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.theme.BdGreenDeep
import com.example.ui.theme.BdGreenPrimary

@Composable
fun CivicHeroBanner(
  totalServices: Int,
  favoritesCount: Int,
  modifier: Modifier = Modifier
) {
  Card(
    modifier = modifier.fillMaxWidth(),
    shape = RoundedCornerShape(18.dp),
    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
  ) {
    Box(
      modifier = Modifier
        .fillMaxWidth()
        .height(132.dp)
    ) {
      Image(
        painter = painterResource(id = R.drawable.img_civic_hero_banner),
        contentDescription = stringResource(R.string.app_full_title),
        contentScale = ContentScale.Crop,
        modifier = Modifier.fillMaxSize()
      )
      Box(
        modifier = Modifier
          .fillMaxSize()
          .background(
            Brush.horizontalGradient(
              colors = listOf(
                BdGreenDeep.copy(alpha = 0.90f),
                BdGreenPrimary.copy(alpha = 0.65f),
                Color.Transparent
              )
            )
          )
      )
      Column(
        modifier = Modifier
          .fillMaxSize()
          .padding(16.dp),
        verticalArrangement = Arrangement.SpaceBetween
      ) {
        Surface(
          shape = RoundedCornerShape(50),
          color = Color.White.copy(alpha = 0.18f)
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
          ) {
            Icon(
              imageVector = Icons.Filled.VerifiedUser,
              contentDescription = null,
              tint = Color.White,
              modifier = Modifier.size(13.dp)
            )
            Text(
              text = "অফিসিয়াল .gov.bd পোর্টাল ডিরেক্টরি",
              style = MaterialTheme.typography.labelSmall,
              color = Color.White
            )
          }
        }

        Column {
          Text(
            text = "সব জরুরি নাগরিক সেবা এক ঠিকানায়",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = Color.White
          )
          Spacer(modifier = Modifier.height(2.dp))
          Text(
            text = "মোট $totalServices+ সরকারি ওয়েবসাইট ও অ্যাপ • সেভ করা: $favoritesCount টি",
            style = MaterialTheme.typography.bodySmall,
            color = Color.White.copy(alpha = 0.92f)
          )
        }
      }
    }
  }
}

@Composable
fun AdBannerSlot(
  label: String,
  tag: String,
  modifier: Modifier = Modifier
) {
  val strokeColor = MaterialTheme.colorScheme.outline
  Box(
    modifier = modifier
      .fillMaxWidth()
      .height(64.dp)
      .clip(RoundedCornerShape(12.dp))
      .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f))
      .testTag(tag),
    contentAlignment = Alignment.Center
  ) {
    Canvas(modifier = Modifier.fillMaxSize()) {
      drawRoundRect(
        color = strokeColor,
        style = Stroke(
          width = 2.5f,
          pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 8f), 0f)
        ),
        cornerRadius = CornerRadius(12.dp.toPx(), 12.dp.toPx())
      )
    }
    Row(
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      modifier = Modifier.padding(horizontal = 16.dp)
    ) {
      Icon(
        imageVector = Icons.Filled.AdsClick,
        contentDescription = null,
        tint = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = Modifier.size(18.dp)
      )
      Text(
        text = label,
        style = MaterialTheme.typography.labelMedium,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        textAlign = TextAlign.Center
      )
    }
  }
}

@Composable
fun UserGuideSection(modifier: Modifier = Modifier) {
  var expanded by rememberSaveable { mutableStateOf(true) }

  Card(
    modifier = modifier
      .fillMaxWidth()
      .testTag("user_guide_section"),
    shape = RoundedCornerShape(18.dp),
    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
  ) {
    Column(modifier = Modifier.fillMaxWidth()) {
      Row(
        modifier = Modifier
          .fillMaxWidth()
          .clickable { expanded = !expanded }
          .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
      ) {
        Row(
          modifier = Modifier.weight(1f),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
          Box(
            modifier = Modifier
              .size(36.dp)
              .clip(RoundedCornerShape(10.dp))
              .background(MaterialTheme.colorScheme.primaryContainer),
            contentAlignment = Alignment.Center
          ) {
            Icon(
              imageVector = Icons.Filled.MenuBook,
              contentDescription = null,
              tint = MaterialTheme.colorScheme.primary,
              modifier = Modifier.size(20.dp)
            )
          }
          Text(
            text = stringResource(R.string.guide_section_title),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
          )
        }
        Icon(
          imageVector = if (expanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
          contentDescription = null,
          tint = MaterialTheme.colorScheme.onSurfaceVariant
        )
      }

      AnimatedVisibility(visible = expanded) {
        Column(
          modifier = Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp, bottom = 16.dp),
          verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
          HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
          GuideStepRow(
            number = "১",
            title = "অফিসিয়াল ডোমেইন যাচাই (.gov.bd)",
            detail = "যেকোনো ব্যক্তিগত তথ্য বা আবেদন জমা দেওয়ার আগে ব্রাউজারের অ্যাড্রেস বারে সঠিক .gov.bd ডোমেইন নিশ্চিত করুন।"
          )
          GuideStepRow(
            number = "২",
            title = "প্রয়োজনীয় কাগজপত্র ও মোবাইল নম্বর",
            detail = "আবেদনের পূর্বেই এনআইডি, জন্ম নিবন্ধন, সচল মোবাইল নম্বর ও স্ক্যান করা ছবি হাতের কাছে রাখুন।"
          )
          GuideStepRow(
            number = "৩",
            title = "ওটিপি (OTP) ও পাসওয়ার্ড গোপন রাখুন",
            detail = "সরকারি পোর্টাল বা ব্যাংক থেকে আসা কোনো ওটিপি, পিন বা পাসওয়ার্ড কখনোই কারো সাথে শেয়ার করবেন না।"
          )
          GuideStepRow(
            number = "৪",
            title = "নিরাপদ ফি পরিশোধ ও রশিদ সংরক্ষণ",
            detail = "কেবলমাত্র পোর্টালের নির্ধারিত এ-চালান, Ekpay বা অফিসিয়াল পেমেন্ট গেটওয়ে ব্যবহার করুন এবং ট্র্যাকিং নম্বর সংরক্ষণ করুন।"
          )
          GuideStepRow(
            number = "৫",
            title = "জরুরি সরকারি হেল্পলাইন",
            detail = "জরুরি সাহায্য: ৯৯৯ • সরকারি তথ্য সেবা: ৩৩৩ • স্বাস্থ্য বাতায়ন: ১৬২৬৩ • ভূমি সেবা: ১৬১২২।"
          )
        }
      }
    }
  }
}

@Composable
private fun GuideStepRow(
  number: String,
  title: String,
  detail: String
) {
  Row(
    modifier = Modifier.fillMaxWidth(),
    verticalAlignment = Alignment.Top,
    horizontalArrangement = Arrangement.spacedBy(10.dp)
  ) {
    Box(
      modifier = Modifier
        .padding(top = 2.dp)
        .size(24.dp)
        .clip(RoundedCornerShape(8.dp))
        .background(MaterialTheme.colorScheme.primary),
      contentAlignment = Alignment.Center
    ) {
      Text(
        text = number,
        style = MaterialTheme.typography.labelMedium,
        fontWeight = FontWeight.Bold,
        color = Color.White
      )
    }
    Column(modifier = Modifier.weight(1f)) {
      Text(
        text = title,
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.SemiBold,
        color = MaterialTheme.colorScheme.onSurface
      )
      Text(
        text = detail,
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant
      )
    }
  }
}

@Composable
fun ComplianceFooter(
  onPrivacyPolicyClick: () -> Unit,
  onDisclaimerClick: () -> Unit,
  modifier: Modifier = Modifier
) {
  Surface(
    modifier = modifier
      .fillMaxWidth()
      .testTag("compliance_footer"),
    shape = RoundedCornerShape(18.dp),
    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f),
    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
  ) {
    Column(
      modifier = Modifier
        .fillMaxWidth()
        .padding(16.dp),
      horizontalAlignment = Alignment.CenterHorizontally,
      verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
      ) {
        Icon(
          imageVector = Icons.Filled.Info,
          contentDescription = null,
          tint = MaterialTheme.colorScheme.primary,
          modifier = Modifier.size(16.dp)
        )
        Text(
          text = "তথ্যমূলক নাগরিক ডিরেক্টরি (অফিসিয়াল পোর্টাল সংযোগকারী)",
          style = MaterialTheme.typography.labelLarge,
          fontWeight = FontWeight.SemiBold,
          color = MaterialTheme.colorScheme.onSurface
        )
      }

      Text(
        text = "এই অ্যাপটি কোনো সরকারি সংস্থার নিজস্ব অ্যাপ নয়। এটি নাগরিক সুবিধার্থে বাংলাদেশ সরকারের অফিসিয়াল ওয়েবসাইটসমূহের লিংক একত্রিত করে এবং কোনো ব্যক্তিগত তথ্য সংগ্রহ করে না।",
        style = MaterialTheme.typography.bodySmall,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        textAlign = TextAlign.Center
      )

      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
      ) {
        OutlinedButton(
          onClick = onPrivacyPolicyClick,
          modifier = Modifier
            .weight(1f)
            .height(48.dp)
            .testTag("footer_privacy_button"),
          shape = RoundedCornerShape(12.dp)
        ) {
          Icon(
            imageVector = Icons.Filled.PrivacyTip,
            contentDescription = null,
            modifier = Modifier.size(16.dp)
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = "Privacy Policy",
            style = MaterialTheme.typography.labelMedium,
            maxLines = 1
          )
        }
        OutlinedButton(
          onClick = onDisclaimerClick,
          modifier = Modifier
            .weight(1f)
            .height(48.dp)
            .testTag("footer_disclaimer_button"),
          shape = RoundedCornerShape(12.dp)
        ) {
          Icon(
            imageVector = Icons.Filled.Gavel,
            contentDescription = null,
            modifier = Modifier.size(16.dp)
          )
          Spacer(modifier = Modifier.width(6.dp))
          Text(
            text = "Disclaimer",
            style = MaterialTheme.typography.labelMedium,
            maxLines = 1
          )
        }
      }
    }
  }
}

@Composable
fun EmptyServicesState(
  isFavoritesTab: Boolean,
  modifier: Modifier = Modifier
) {
  Column(
    modifier = modifier
      .fillMaxWidth()
      .padding(vertical = 36.dp, horizontal = 24.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.spacedBy(10.dp)
  ) {
    Box(
      modifier = Modifier
        .size(64.dp)
        .clip(RoundedCornerShape(18.dp))
        .background(MaterialTheme.colorScheme.primaryContainer),
      contentAlignment = Alignment.Center
    ) {
      Icon(
        imageVector = Icons.Filled.SearchOff,
        contentDescription = null,
        tint = MaterialTheme.colorScheme.primary,
        modifier = Modifier.size(32.dp)
      )
    }
    Text(
      text = stringResource(
        if (isFavoritesTab) R.string.no_favorites_title else R.string.no_results_title
      ),
      style = MaterialTheme.typography.titleMedium,
      fontWeight = FontWeight.Bold,
      color = MaterialTheme.colorScheme.onSurface,
      textAlign = TextAlign.Center
    )
    Text(
      text = stringResource(
        if (isFavoritesTab) R.string.no_favorites_subtitle else R.string.no_results_subtitle
      ),
      style = MaterialTheme.typography.bodyMedium,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
      textAlign = TextAlign.Center
    )
  }
}
