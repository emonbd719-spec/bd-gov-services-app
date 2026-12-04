package com.example.data

import androidx.compose.runtime.Immutable

enum class ServiceType(val labelBn: String) {
  WEBSITE("ওয়েবসাইট"),
  APP("অ্যাপ")
}

enum class ServiceCategory(val id: String, val labelBn: String) {
  ALL("all", "সব"),
  FAVORITES("favorites", "ফেভারিট"),
  IDENTITY("identity", "পরিচয় ও নাগরিক"),
  PASSPORT("passport", "পাসপোর্ট ও প্রবাসী"),
  LAND_TAX("land_tax", "ভূমি ও কর"),
  EDUCATION_JOBS("education_jobs", "শিক্ষা ও চাকরি"),
  TRANSPORT("transport", "পরিবহন"),
  UTILITY("utility", "ইউটিলিটি ও বিল"),
  AGRI_HEALTH("agri_health", "কৃষি ও স্বাস্থ্য")
}

@Immutable
data class GovService(
  val id: String,
  val titleBn: String,
  val descriptionBn: String,
  val url: String,
  val category: ServiceCategory,
  val type: ServiceType,
  val domainDisplay: String,
  val searchKeywords: String
)

object ServiceCatalog {
  val services: List<GovService> = listOf(
    // পরিচয় ও নাগরিক
    GovService(
      id = "nid",
      titleBn = "এনআইডি সেবা",
      descriptionBn = "নতুন জাতীয় পরিচয়পত্র আবেদন, তথ্য সংশোধন, স্মার্ট কার্ড স্ট্যাটাস ও অনলাইন কপি ডাউনলোড।",
      url = "https://services.nidw.gov.bd/",
      category = ServiceCategory.IDENTITY,
      type = ServiceType.WEBSITE,
      domainDisplay = "services.nidw.gov.bd",
      searchKeywords = "nid national id card voter নির্বাচন কমিশন পরিচয়পত্র এনআইডি ভোটার"
    ),
    GovService(
      id = "bdris",
      titleBn = "জন্ম ও মৃত্যু নিবন্ধন",
      descriptionBn = "অনলাইনে জন্ম নিবন্ধন সনদ আবেদন, সংশোধন ও তথ্য যাচাই (BDRIS)।",
      url = "https://bdris.gov.bd/",
      category = ServiceCategory.IDENTITY,
      type = ServiceType.WEBSITE,
      domainDisplay = "bdris.gov.bd",
      searchKeywords = "birth death certificate registration bdris জন্ম নিবন্ধন মৃত্যু সনদ"
    ),
    GovService(
      id = "mygov",
      titleBn = "আমার সরকার myGov",
      descriptionBn = "এক প্ল্যাটফর্মে বাংলাদেশের সকল সরকারি ডিজিটাল সেবা ও আবেদন ট্র্যাকিং।",
      url = "https://www.mygov.bd/",
      category = ServiceCategory.IDENTITY,
      type = ServiceType.APP,
      domainDisplay = "mygov.bd",
      searchKeywords = "mygov amar sorkar a2i digital service আমার সরকার ডিজিটাল সেবা"
    ),
    GovService(
      id = "prottoyon",
      titleBn = "প্রত্যয়ন পোর্টাল",
      descriptionBn = "নাগরিকত্ব, ওয়ারিশ, চারিত্রিক ও বিভিন্ন ইউনিয়ন/পৌরসভা প্রত্যয়নপত্র অনলাইনে সংগ্রহ।",
      url = "https://prottoyon.gov.bd/",
      category = ServiceCategory.IDENTITY,
      type = ServiceType.WEBSITE,
      domainDisplay = "prottoyon.gov.bd",
      searchKeywords = "prottoyon certificate warish নাগরিকত্ব ওয়ারিশ সনদ প্রত্যয়ন"
    ),
    GovService(
      id = "pcc",
      titleBn = "পুলিশ ক্লিয়ারেন্স",
      descriptionBn = "বিদেশ গমন বা চাকরির জন্য অনলাইনে বাংলাদেশ পুলিশের ক্লিয়ারেন্স সার্টিফিকেট আবেদন।",
      url = "https://pcc.police.gov.bd/",
      category = ServiceCategory.IDENTITY,
      type = ServiceType.WEBSITE,
      domainDisplay = "pcc.police.gov.bd",
      searchKeywords = "police clearance certificate pcc পুলিশ ক্লিয়ারেন্স ভেরিফিকেশন"
    ),
    GovService(
      id = "bangladesh_gov",
      titleBn = "বাংলাদেশ জাতীয় তথ্য বাতায়ন",
      descriptionBn = "সকল মন্ত্রণালয়, বিভাগ, জেলা ও উপজেলার অফিসিয়াল সরকারি তথ্য ও ফর্মের মূল পোর্টাল।",
      url = "https://bangladesh.gov.bd/",
      category = ServiceCategory.IDENTITY,
      type = ServiceType.WEBSITE,
      domainDisplay = "bangladesh.gov.bd",
      searchKeywords = "bangladesh national portal info ministry জেলা তথ্য বাতায়ন"
    ),
    GovService(
      id = "dncrp",
      titleBn = "জাতীয় ভোক্তা অধিকার",
      descriptionBn = "পণ্য বা সেবায় প্রতারণার বিরুদ্ধে অনলাইনে ভোক্তা অধিকার সংরক্ষণ অধিদপ্তরে অভিযোগ।",
      url = "https://dncrp.gov.bd/",
      category = ServiceCategory.IDENTITY,
      type = ServiceType.WEBSITE,
      domainDisplay = "dncrp.gov.bd",
      searchKeywords = "consumer rights complaint dncrp ভোক্তা অধিকার অভিযোগ"
    ),
    GovService(
      id = "fireservice",
      titleBn = "ফায়ার সার্ভিস ও সিভিল ডিফেন্স",
      descriptionBn = "অগ্নিনিরাপত্তা সনদ, জরুরি সাহায্য ও ফায়ার স্টেশন যোগাযোগের অফিসিয়াল ওয়েবসাইট।",
      url = "https://fireservice.gov.bd/",
      category = ServiceCategory.IDENTITY,
      type = ServiceType.WEBSITE,
      domainDisplay = "fireservice.gov.bd",
      searchKeywords = "fire service civil defence emergency ফায়ার সার্ভিস অগ্নি নির্বাপণ"
    ),

    // পাসপোর্ট ও প্রবাসী
    GovService(
      id = "epassport",
      titleBn = "ই-পাসপোর্ট",
      descriptionBn = "নতুন ই-পাসপোর্ট অনলাইন আবেদন, অ্যাপয়েন্টমেন্ট ও পাসপোর্ট স্ট্যাটাস চেক।",
      url = "https://www.epassport.gov.bd/",
      category = ServiceCategory.PASSPORT,
      type = ServiceType.WEBSITE,
      domainDisplay = "epassport.gov.bd",
      searchKeywords = "epassport passport status apply online ই পাসপোর্ট আবেদন"
    ),
    GovService(
      id = "amiprobashi",
      titleBn = "আমি প্রবাসী",
      descriptionBn = "বিদেশগামী কর্মীদের বিএমইটি রেজিস্ট্রেশন, পিডিও ট্রেনিং ও স্মার্ট কার্ড সেবা অ্যাপ।",
      url = "https://www.amiprobashi.com/",
      category = ServiceCategory.PASSPORT,
      type = ServiceType.APP,
      domainDisplay = "amiprobashi.com",
      searchKeywords = "ami probashi bmet migrant worker visa আমি প্রবাসী বিএমইটি"
    ),
    GovService(
      id = "bmet_visa",
      titleBn = "বিএমইটি ক্লিয়ারেন্স যাচাই",
      descriptionBn = "অনলাইনে বিদেশগামী কর্মীর বিএমইটি স্মার্ট কার্ড ও ভিসা ক্লিয়ারেন্স যাচাই পোর্টাল।",
      url = "http://www.old.bmet.gov.bd/BMET/onLineVisaCheckAction",
      category = ServiceCategory.PASSPORT,
      type = ServiceType.WEBSITE,
      domainDisplay = "bmet.gov.bd",
      searchKeywords = "bmet clearance visa check online বিএমইটি ভিসা চেক"
    ),
    GovService(
      id = "dip",
      titleBn = "ইমিগ্রেশন ও পাসপোর্ট অধিদপ্তর",
      descriptionBn = "পাসপোর্ট ফি, আঞ্চলিক অফিসের তালিকা, ভিসা ও ইমিগ্রেশন সংক্রান্ত সকল নির্দেশিকা।",
      url = "http://www.dip.gov.bd/",
      category = ServiceCategory.PASSPORT,
      type = ServiceType.WEBSITE,
      domainDisplay = "dip.gov.bd",
      searchKeywords = "dip immigration passport office visa ইমিগ্রেশন পাসপোর্ট অধিদপ্তর"
    ),

    // ভূমি ও কর
    GovService(
      id = "land",
      titleBn = "ভূমি সেবা পোর্টাল",
      descriptionBn = "ভূমি উন্নয়ন কর (খাজনা), খতিয়ান, মৌজা ম্যাপ ও স্মার্ট ভূমি ব্যবস্থাপনার মূল পোর্টাল।",
      url = "https://land.gov.bd/",
      category = ServiceCategory.LAND_TAX,
      type = ServiceType.WEBSITE,
      domainDisplay = "land.gov.bd",
      searchKeywords = "land tax khajna khatian mouza map ভূমি খতিয়ান খাজনা"
    ),
    GovService(
      id = "mutation",
      titleBn = "ই-নামজারি",
      descriptionBn = "জমির নামজারি (মিউটেশন) অনলাইন আবেদন, ফি পরিশোধ ও আবেদনের সর্বশেষ অবস্থা যাচাই।",
      url = "https://mutation.land.gov.bd/",
      category = ServiceCategory.LAND_TAX,
      type = ServiceType.WEBSITE,
      domainDisplay = "mutation.land.gov.bd",
      searchKeywords = "e-mutation namjari land record ই নামজারি মিউটেশন জমি"
    ),
    GovService(
      id = "etaxnbr",
      titleBn = "ই-টিন ও আয়কর e-Return",
      descriptionBn = "অনলাইনে ই-টিন নিবন্ধন, আয়কর রিটার্ন দাখিল এবং ট্যাক্স সার্টিফিকেট ডাউনলোড।",
      url = "https://etaxnbr.gov.bd/",
      category = ServiceCategory.LAND_TAX,
      type = ServiceType.WEBSITE,
      domainDisplay = "etaxnbr.gov.bd",
      searchKeywords = "etin e-tin income tax ereturn nbr ই টিন আয়কর রিটার্ন"
    ),
    GovService(
      id = "nationalsavings",
      titleBn = "জাতীয় সঞ্চয় অধিদপ্তর",
      descriptionBn = "সঞ্চয়পত্রের মুনাফার হার, ফর্ম, নীতিমালা এবং সঞ্চয় স্কিম সম্পর্কিত তথ্য।",
      url = "http://www.nationalsavings.gov.bd/",
      category = ServiceCategory.LAND_TAX,
      type = ServiceType.WEBSITE,
      domainDisplay = "nationalsavings.gov.bd",
      searchKeywords = "sanchaypatra national savings profit সঞ্চয়পত্র জাতীয় সঞ্চয়"
    ),

    // শিক্ষা ও চাকরি
    GovService(
      id = "educationboardresults",
      titleBn = "শিক্ষা বোর্ড রেজাল্ট",
      descriptionBn = "এসএসসি, এইচএসসি ও সমমান পাবলিক পরীক্ষার অফিসিয়াল ফলাফল দেখার ওয়েবসাইট।",
      url = "https://www.educationboardresults.gov.bd/",
      category = ServiceCategory.EDUCATION_JOBS,
      type = ServiceType.WEBSITE,
      domainDisplay = "educationboardresults.gov.bd",
      searchKeywords = "ssc hsc jsc board result marksheet রেজাল্ট ফলাফল শিক্ষা বোর্ড"
    ),
    GovService(
      id = "eboardresults",
      titleBn = "ই-বোর্ড রেজাল্ট",
      descriptionBn = "বিস্তারিত নম্বরপত্রসহ (Marksheet) দ্রুত বোর্ড পরীক্ষার ফলাফল ও প্রতিষ্ঠানের রেজাল্ট।",
      url = "https://eboardresults.com/v2/home",
      category = ServiceCategory.EDUCATION_JOBS,
      type = ServiceType.WEBSITE,
      domainDisplay = "eboardresults.com",
      searchKeywords = "eboard results marksheet ssc hsc ই বোর্ড রেজাল্ট মার্কশিট"
    ),
    GovService(
      id = "nu_admission",
      titleBn = "জাতীয় বিশ্ববিদ্যালয় ভর্তি",
      descriptionBn = "অনার্স, ডিগ্রি ও মাস্টার্স ভর্তি আবেদন, অ্যাডমিট কার্ড এবং ভর্তি ফলাফল পোর্টাল।",
      url = "http://app1.nu.edu.bd/",
      category = ServiceCategory.EDUCATION_JOBS,
      type = ServiceType.WEBSITE,
      domainDisplay = "app1.nu.edu.bd",
      searchKeywords = "national university nu admission honours জাতীয় বিশ্ববিদ্যালয় ভর্তি"
    ),
    GovService(
      id = "bteb",
      titleBn = "কারিগরি শিক্ষা বোর্ড",
      descriptionBn = "ডিপ্লোমা ও কারিগরি শিক্ষা পরীক্ষার রুটিন, নোটিশ, সিলেবাস ও ফলাফল।",
      url = "http://www.bteb.gov.bd/",
      category = ServiceCategory.EDUCATION_JOBS,
      type = ServiceType.WEBSITE,
      domainDisplay = "bteb.gov.bd",
      searchKeywords = "bteb technical diploma board result কারিগরি শিক্ষা বোর্ড"
    ),
    GovService(
      id = "alljobs_teletalk",
      titleBn = "টেলিটক সরকারি চাকরি All Jobs",
      descriptionBn = "সকল সরকারি, স্বায়ত্তশাসিত ও ব্যাংকের নিয়োগ বিজ্ঞপ্তি এবং অনলাইন আবেদন পোর্টাল।",
      url = "https://alljobs.teletalk.com.bd/",
      category = ServiceCategory.EDUCATION_JOBS,
      type = ServiceType.WEBSITE,
      domainDisplay = "alljobs.teletalk.com.bd",
      searchKeywords = "govt jobs teletalk circular apply admit card সরকারি চাকরি টেলিটক"
    ),
    GovService(
      id = "bpsc",
      titleBn = "বিপিএসসি BPSC",
      descriptionBn = "বিসিএস ও নন-ক্যাডার নিয়োগ বিজ্ঞপ্তি, পরীক্ষার সময়সূচি ও ফলাফল (কর্ম কমিশন)।",
      url = "http://www.bpsc.gov.bd/",
      category = ServiceCategory.EDUCATION_JOBS,
      type = ServiceType.WEBSITE,
      domainDisplay = "bpsc.gov.bd",
      searchKeywords = "bpsc bcs job circular result বিসিএস বিপিএসসি চাকরি"
    ),

    // পরিবহন
    GovService(
      id = "railway_eticket",
      titleBn = "বাংলাদেশ রেলওয়ে ই-টিকিট",
      descriptionBn = "ট্রেনের সময়সূচি, আসন প্রাপ্যতা যাচাই এবং অনলাইনে রেল টিকিট বুকিং পোর্টাল ও অ্যাপ।",
      url = "https://eticket.railway.gov.bd/",
      category = ServiceCategory.TRANSPORT,
      type = ServiceType.APP,
      domainDisplay = "eticket.railway.gov.bd",
      searchKeywords = "railway train ticket shohoz rail sheba রেলওয়ে ট্রেন টিকিট"
    ),
    GovService(
      id = "brta",
      titleBn = "বিআরটিএ সার্ভিস পোর্টাল BRTA",
      descriptionBn = "ড্রাইভিং লাইসেন্স, লার্নার আবেদন, গাড়ির ডিজিটাল ফিটনেস ও ট্যাক্স টোকেন সেবা।",
      url = "https://bsp.brta.gov.bd/",
      category = ServiceCategory.TRANSPORT,
      type = ServiceType.WEBSITE,
      domainDisplay = "bsp.brta.gov.bd",
      searchKeywords = "brta driving license learner vehicle registration বিআরটিএ লাইসেন্স"
    ),
    GovService(
      id = "biman",
      titleBn = "বিমান বাংলাদেশ এয়ারলাইন্স",
      descriptionBn = "অভ্যন্তরীণ ও আন্তর্জাতিক ফ্লাইট টিকিট বুকিং, ফ্লাইট স্ট্যাটাস ও চেক-ইন সেবা।",
      url = "https://www.biman-airlines.com/",
      category = ServiceCategory.TRANSPORT,
      type = ServiceType.WEBSITE,
      domainDisplay = "biman-airlines.com",
      searchKeywords = "biman bangladesh airlines flight ticket বিমান এয়ারলাইন্স টিকিট"
    ),

    // ইউটিলিটি ও বিল
    GovService(
      id = "breb",
      titleBn = "পল্লী বিদ্যুৎ সমিতি BREB",
      descriptionBn = "নতুন বিদ্যুৎ সংযোগের আবেদন, মিটার তথ্য এবং পল্লী বিদ্যুতায়ন বোর্ডের অনলাইন সেবা।",
      url = "http://www.reb.gov.bd/",
      category = ServiceCategory.UTILITY,
      type = ServiceType.WEBSITE,
      domainDisplay = "reb.gov.bd",
      searchKeywords = "breb reb palli bidyut electricity bill পল্লী বিদ্যুৎ সংযোগ"
    ),
    GovService(
      id = "desco",
      titleBn = "ডেসকো DESCO",
      descriptionBn = "ঢাকা উত্তর এলাকার প্রিপেইড ও পোস্টপেইড বিদ্যুৎ বিল, রিচার্জ ও অভিযোগ কেন্দ্র।",
      url = "https://www.desco.org.bd/",
      category = ServiceCategory.UTILITY,
      type = ServiceType.WEBSITE,
      domainDisplay = "desco.org.bd",
      searchKeywords = "desco dhaka electricity bill prepaid ডেসকো বিদ্যুৎ বিল"
    ),
    GovService(
      id = "titasgas",
      titleBn = "তিতাস গ্যাস",
      descriptionBn = "গ্যাস বিল পরিশোধ নির্দেশিকা, প্রিপেইড মিটার রিচার্জ ও জরুরি গ্যাস লিকেজ অভিযোগ।",
      url = "https://www.titasgas.org.bd/",
      category = ServiceCategory.UTILITY,
      type = ServiceType.WEBSITE,
      domainDisplay = "titasgas.org.bd",
      searchKeywords = "titas gas bill prepaid meter complaint তিতাস গ্যাস বিল"
    ),
    GovService(
      id = "dwasa",
      titleBn = "ঢাকা ওয়াসা Dhaka WASA",
      descriptionBn = "অনলাইন পানির বিল যাচাই, নতুন পানির সংযোগ আবেদন ও গ্রাহক অভিযোগ নিষ্পত্তি।",
      url = "https://dwasa.org.bd/",
      category = ServiceCategory.UTILITY,
      type = ServiceType.WEBSITE,
      domainDisplay = "dwasa.org.bd",
      searchKeywords = "dhaka wasa water bill connection ঢাকা ওয়াসা পানি বিল"
    ),

    // কৃষি ও স্বাস্থ্য
    GovService(
      id = "krishi",
      titleBn = "কৃষি বাতায়ন",
      descriptionBn = "ফসল চাষাবাদ পদ্ধতি, রোগবালাই দমন, আবহাওয়া সতর্কতা ও কৃষকের ডিজিটাল পরামর্শ।",
      url = "http://www.krishi.gov.bd/",
      category = ServiceCategory.AGRI_HEALTH,
      type = ServiceType.WEBSITE,
      domainDisplay = "krishi.gov.bd",
      searchKeywords = "krishi agriculture farming crop advice কৃষি বাতায়ন ফসল"
    ),
    GovService(
      id = "dghs",
      titleBn = "স্বাস্থ্য বাতায়ন",
      descriptionBn = "স্বাস্থ্য অধিদপ্তরের হাসপাতাল তথ্য, চিকিৎসাসেবা নির্দেশিকা ও ১৬২৬৩ হেল্পলাইন।",
      url = "https://dghs.gov.bd/",
      category = ServiceCategory.AGRI_HEALTH,
      type = ServiceType.WEBSITE,
      domainDisplay = "dghs.gov.bd",
      searchKeywords = "health dghs hospital 16263 medical স্বাস্থ্য বাতায়ন হাসপাতাল"
    ),
    GovService(
      id = "nhd_999",
      titleBn = "জাতীয় জরুরি সেবা ৯৯৯",
      descriptionBn = "পুলিশ, ফায়ার সার্ভিস ও অ্যাম্বুলেন্স সংক্রান্ত ২৪ ঘণ্টার টোল-ফ্রি ৯৯৯ জরুরি সেবা পোর্টাল।",
      url = "http://www.nhd.gov.bd/",
      category = ServiceCategory.AGRI_HEALTH,
      type = ServiceType.APP,
      domainDisplay = "nhd.gov.bd",
      searchKeywords = "999 national emergency police ambulance fire জরুরি সেবা ৯৯৯"
    ),
    GovService(
      id = "uttoradhikar",
      titleBn = "উত্তরাধিকার ক্যালকুলেটর",
      descriptionBn = "মুসলিম ও হিন্দু পারিবারিক আইন অনুযায়ী জমি ও সম্পত্তির অংশীদারিত্ব হিসাব ক্যালকুলেটর।",
      url = "http://xn--d5by7bap7cc3ici3m.xn--54b7fta0cc/",
      category = ServiceCategory.AGRI_HEALTH,
      type = ServiceType.APP,
      domainDisplay = "উত্তরাধিকার.বাংলা",
      searchKeywords = "uttoradhikar inheritance property calculator উত্তরাধিকার সম্পত্তি হিসাব"
    )
  )
}
