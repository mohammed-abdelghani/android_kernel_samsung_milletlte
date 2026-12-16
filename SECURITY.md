<!-- SPDX-License-Identifier: GPL-2.0-only -->

# Security Policy — android_kernel_samsung_milletlte

<a id="english"></a>
## English

## Reporting a vulnerability

Report suspected kernel vulnerabilities privately via a GitHub security advisory on this repository or through the maintainer's GitHub profile. Do not open public issues for unpatched vulnerabilities.

Include: affected kernel version/config, reproduction steps, and impact. This is a Linux 3.4 kernel — many upstream vulnerabilities are unpatched by definition; reports should focus on milletlte-specific modifications (device tree, milletlte drivers, build config) where practical.

## Scope notes

- Project-specific code: `arch/arm/boot/dts/msm8226/msm8226-sec-milletlteeur-*`, `arch/arm/mach-msm/board-millet-gpiomux.c`, milletlte-specific drivers under `drivers/`, and the defconfigs.
- The `android/configs/` fragments enable Android security features; regressions there are in scope.
- Upstream Linux 3.4 issues are out of scope for this repository; report them to the upstream/Linux security process instead.

---

<a id="arabic"></a>

<div dir="rtl" lang="ar">

## العربية

## الإبلاغ عن ثغرة أمنية

أبلغ عن ثغرات النواة المشتبه بها بشكل خاص عبر إشعار أمني (security advisory) على GitHub لهذا المستودع أو عبر ملف المشرف على GitHub. لا تفتح مشاكل عامة للثغرات غير المُصلَحة.

أرفق: إصدار/تهيئة النواة المتأثرة، وخطوات إعادة الإنتاج، والأثر. هذه نواة Linux 3.4 — فكثير من ثغرات المنبع غير مُصلَحة بحكم التعريف؛ وينبغي أن تركز البلاغات على تعديلات milletlte الخاصة (‏شجرة الأجهزة، ومشغّلات milletlte، وتهيئة البناء) حيثما أمكن.

## ملاحظات النطاق

- الشيفرة الخاصة بالمشروع: `arch/arm/boot/dts/msm8226/msm8226-sec-milletlteeur-*` و`arch/arm/mach-msm/board-millet-gpiomux.c` ومشغّلات milletlte تحت `drivers/` وملفات defconfig.
- أجزاء `android/configs/` تفعّل ميزات أمان أندرويد؛ والتراجعات فيها مشمولة.
- مشاكل Linux 3.4 المنبعية خارج نطاق هذا المستودع؛ أبلغ عنها عبر عملية أمان Linux/المنبع بدلًا من ذلك.

</div>
