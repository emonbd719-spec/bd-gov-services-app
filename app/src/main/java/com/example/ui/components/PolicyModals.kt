package com.example.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.PrivacyTip
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R

enum class PolicyTab(val index: Int) {
  PRIVACY(0),
  DISCLAIMER(1)
}

@Composable
fun PolicyComplianceDialog(
  initialTab: PolicyTab,
  onDismiss: () -> Unit
) {
  var selectedTabIndex by rememberSaveable(initialTab) { mutableIntStateOf(initialTab.index) }

  AlertDialog(
    onDismissRequest = onDismiss,
    shape = RoundedCornerShape(22.dp),
    title = {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
      ) {
        Icon(
          imageVector = if (selectedTabIndex == 0) Icons.Filled.PrivacyTip else Icons.Filled.Gavel,
          contentDescription = null,
          tint = MaterialTheme.colorScheme.primary
        )
        Text(
          text = if (selectedTabIndex == 0) {
            stringResource(R.string.privacy_policy_title)
          } else {
            stringResource(R.string.disclaimer_title)
          },
          style = MaterialTheme.typography.titleMedium,
          fontWeight = FontWeight.Bold
        )
      }
    },
    text = {
      Column(modifier = Modifier.fillMaxWidth()) {
        TabRow(selectedTabIndex = selectedTabIndex) {
          Tab(
            selected = selectedTabIndex == 0,
            onClick = { selectedTabIndex = 0 },
            text = { Text("Privacy Policy", style = MaterialTheme.typography.labelMedium) }
          )
          Tab(
            selected = selectedTabIndex == 1,
            onClick = { selectedTabIndex = 1 },
            text = { Text("Disclaimer", style = MaterialTheme.typography.labelMedium) }
          )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Column(
          modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState()),
          verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
          if (selectedTabIndex == 0) {
            PolicyParagraph(
              heading = "১. ব্যক্তিগত তথ্য সংগ্রহ না করা",
              body = "‘বাংলাদেশ সরকারি জরুরি সেবা ও অ্যাপ’ শুধুমাত্র একটি তথ্যমূলক ডিরেক্টরি অ্যাপ। এই অ্যাপ ব্যবহারকারীর নাম, এনআইডি নম্বর, ফোন নম্বর, ইমেইল বা কোনো প্রকার ব্যক্তিগত তথ্য সংগ্রহ, সংরক্ষণ বা তৃতীয় পক্ষের কাছে শেয়ার করে না।"
            )
            PolicyParagraph(
              heading = "২. লোকাল স্টোরেজ (ফেভারিট তালিকা)",
              body = "আপনি যে সেবাগুলো 'সেভ' বাটনে ট্যাপ করে ফেভারিট হিসেবে সংরক্ষণ করেন, তা কেবল আপনার নিজস্ব ডিভাইসের লোকাল স্টোরেজে (Android DataStore) সংরক্ষিত থাকে।"
            )
            PolicyParagraph(
              heading = "৩. বহিরাগত সরকারি ওয়েবসাইট",
              body = "‘সেবা খুলুন ↗’ বাটনে ট্যাপ করলে আপনাকে সরাসরি সংশ্লিষ্ট অফিসিয়াল ওয়েবসাইটে (.gov.bd বা অনুমোদিত পোর্টাল) নিয়ে যাওয়া হয়। সেই ওয়েবসাইটগুলোর গোপনীয়তা নীতি সংশ্লিষ্ট কর্তৃপক্ষ কর্তৃক পরিচালিত হয়।"
            )
            HorizontalDivider(modifier = Modifier.padding(vertical = 2.dp))
            Text(
              text = "English Summary: This app is an informational directory linking to official Bangladesh government portals and does not collect or store any personal user data. Saved favorites remain strictly local on your device.",
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant
            )
          } else {
            PolicyParagraph(
              heading = "১. সরকারি প্রতিনিধিত্ব নয় (Non-Affiliation)",
              body = "এই অ্যাপটি কোনো সরকারি প্রতিষ্ঠান, মন্ত্রণালয় বা বাংলাদেশ সরকারের অফিসিয়াল অ্যাপ নয়। এটি কেবল জনসাধারণের সুবিধার্থে উন্মুক্ত সরকারি পোর্টালগুলোর লিংক একত্রে উপস্থাপন করে।"
            )
            PolicyParagraph(
              heading = "২. তথ্যের উৎস ও স্বত্বাধিকার",
              body = "প্রদর্শিত সকল সরকারি পোর্টাল, নাম ও সেবা সংশ্লিষ্ট সরকারি অধিদপ্তর ও মন্ত্রণালয়ের (যেমন: নির্বাচন কমিশন, পাসপোর্ট অধিদপ্তর, ভূমি মন্ত্রণালয়, শিক্ষা বোর্ড) নিজস্ব সম্পত্তি ও পরিচালনাধীন।"
            )
            PolicyParagraph(
              heading = "৩. সঠিকতা ও লেনদেন সতর্কতা",
              body = "যেকোনো আবেদন বা আর্থিক লেনদেন করার আগে অনুগ্রহ করে অফিসিয়াল ব্রাউজার অ্যাড্রেস (.gov.bd) যাচাই করে নিন। কোনো সরকারি ওয়েবসাইটের সাময়িক পরিবর্তন বা ডাউনটাইমের জন্য এই ডিরেক্টরি দায়ী নয়।"
            )
            HorizontalDivider(modifier = Modifier.padding(vertical = 2.dp))
            Text(
              text = "Disclaimer: This application does not represent any government entity. All external links direct to publicly accessible official portals of Bangladesh.",
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant
            )
          }
        }
      }
    },
    confirmButton = {
      Button(
        onClick = onDismiss,
        modifier = Modifier
          .height(48.dp)
          .testTag("policy_modal_close_button")
      ) {
        Text(text = stringResource(R.string.close))
      }
    }
  )
}

@Composable
private fun PolicyParagraph(
  heading: String,
  body: String
) {
  Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
    Text(
      text = heading,
      style = MaterialTheme.typography.titleSmall,
      fontWeight = FontWeight.Bold,
      color = MaterialTheme.colorScheme.onSurface
    )
    Text(
      text = body,
      style = MaterialTheme.typography.bodySmall,
      color = MaterialTheme.colorScheme.onSurfaceVariant
    )
  }
}
