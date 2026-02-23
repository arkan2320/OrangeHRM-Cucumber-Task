// ✅ 1. تعديل الباكيج حسب المكان الجديد
package com.saucedemo.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        // ✅ 2. استخدام المسار النسبي من بداية المشروع
        features = "src/test/resources/features",

        // ✅ ✅ 3. التعديل الأهم: كتابة اسم الباكيج التي تحتوي على الخطوات (بالنقط)
        glue = "com.saucedemo.steps",

        plugin = {"pretty", "html:target/cucumber-reports.html",
                "json:target/cucumber-reports.json",
                "junit:target/cucumber-reports.xml"},

        // ⚠️ تأكد إن ملف الفيتشر بتاعك فيه سيناريو واخد التاج ده
        tags = "@smoke"
)
public class Runner extends AbstractTestNGCucumberTests {

}