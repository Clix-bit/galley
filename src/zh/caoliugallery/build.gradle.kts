import io.github.keiyoushi.gradle.api.ContentWarning

plugins {
    alias(kei.plugins.extension)
}

keiyoushi {
    name = "CaoliuGallery"
    versionCode = 0
    contentWarning = ContentWarning.NSFW

    source {
        lang = "zh"
        baseUrl = "https://ch.86m8q6.vip"
    }

    deeplink {
        host("ch.86m8q6.vip")
        path("/htm_data/..*")
        path("/read.php")
    }
}
