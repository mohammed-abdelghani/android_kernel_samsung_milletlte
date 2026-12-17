<!-- SPDX-License-Identifier: GPL-2.0-only -->

# Device tree and config reference — android_kernel_samsung_milletlte

<a id="english"></a>
## English

## Defconfigs (`arch/arm/configs/`)

| File | Used for | Notes |
| ---- | -------- | ----- |
| `evolution_milletlte_defconfig` | Normal kernel image | Selected by `TARGET_KERNEL_CONFIG` in the device `BoardConfig.mk`. `CONFIG_LOCALVERSION=""`, `CONFIG_LOCALVERSION_AUTO=y`, `CONFIG_MODULES=y`. |
| `evolution_milletlte_recovery_defconfig` | Recovery kernel image | Selected by `TARGET_KERNEL_RECOVERY_CONFIG`. Same localversion/module settings. |
| `msm8226-sec_milletlte_defconfig` | Samsung-secured variant configuration | Present for reference/alternate builds; not referenced by the device tree. |

All three merge cleanly with `make ARCH=arm O=<dir> <name>` — verified on the documentation machine.

## Notable config options (from merged `.config`)

| Option | Value | Effect |
| ------ | ----- | ------ |
| `CONFIG_ARCH_MSM8226` | `y` | Enables MSM8226 machine support and the milletlte DTS build rule. |
| `CONFIG_ARCH_MSM8926_LTE` | `y` | MSM8926 LTE variant (LTE modem platform). |
| `CONFIG_SEC_MILLETLTE_COMMON` | `y` | Shared millet LTE machine configuration. |
| `CONFIG_MACH_MILLETLTE_OPEN` | `y` | Open-market millet LTE board variant. |
| `CONFIG_SEC_MILLET_PROJECT` | `y` | millet-family project support (gpiomux, panel, sensors). |
| `CONFIG_MODULES` | `y` | Loadable kernel modules enabled. |
| `CONFIG_ANDROID` | `y` | Android kernel options (binder, logger, etc.). |
| `CONFIG_ANDROID_BINDER_DEVICES` | `binder,hwbinder,vndbinder` | Binder device nodes. |
| `CONFIG_ANDROID_PERSISTENT_RAM`, `CONFIG_ANDROID_RAM_CONSOLE` | `y` | Persistent RAM and pstore-style RAM console for crash logs. |
| `CONFIG_PREEMPT` | `y` | Preemptible kernel. |
| `CONFIG_HZ` | `1000` | Timer frequency raised to 1000 Hz (project commit). |
| `CONFIG_IKCONFIG`, `CONFIG_KALLSYMS`, `CONFIG_DEVTMPFS` | not set | Kernel config/proc/kallsyms/devtmpfs disabled in the recovery defconfig sample. |
| `CONFIG_USE_OF` | `y` | OpenFirmware/device-tree support. |
| `CONFIG_BUILD_ARM_APPEND_DTB_IMAGE` | not set | DTBs are appended by the build scripts, not Kbuild. |

## Device-tree files (`arch/arm/boot/dts/msm8226/`)

| DTS | model string | Purpose |
| --- | ------------ | ------- |
| `msm8926-sec-milletlte-r00.dts` | `[MILLET-LTE-OPEN] Rev-00-MTP-v1` | Board revision 00 |
| `msm8926-sec-milletlte-r01.dts` | `[MILLET-LTE-OPEN] Rev-01-MTP-v1` | Board revision 01 |
| `msm8926-sec-milletlte-r02.dts` | `[MILLET-LTE-OPEN] Rev-02-MTP-v1` | Board revision 02 |
| `msm8926-sec-milletlte-r03.dts` | `[MILLET-LTE-OPEN] Rev-03-MTP-v1` | Board revision 03 |
| `msm8926-sec-milletlte-r04.dts` | `[MILLET-LTE-OPEN] Rev-04-MTP-v1` | Board revision 04 |

Each `.dts` has a matching `.dtsi` holding revision deltas. Root `compatible` is `qcom,msm8226-mtp`, `qcom,msm8226`, `qcom,mtp`. `msm8226-camera-sensor-mtp-millet_eur-r02.dtsi` is an additional camera-sensor include.

## Android config fragments (`android/configs/`)

`android-base.cfg` and `android-recommended.cfg` are Kconfig fragments per the kernel's Android configuration guide; merge them into a device defconfig with:

```bash
ARCH=arm scripts/kconfig/merge_config.sh arch/arm/configs/<device>_defconfig \
    android/configs/android-base.cfg android/configs/android-recommended.cfg
```

## Machine support

- `arch/arm/mach-msm/board-millet-gpiomux.c` — milletlte GPIO mux/pin configurations (`millet_nc_gpio_cfgs`), built under `CONFIG_SEC_MILLET_PROJECT`.
- MSM8226 thermistor support objects in `arch/arm/mach-msm/Makefile`.
- Millet-specific display (`drivers/video/msm/mdss/mdss_millet_panel.h`) and camera sensor headers (`drivers/media/platform/msm/camera_v2/sensor/*millet*`) exist in the driver tree.

## Hardware support map

The following map was verified against `evolution_milletlte_defconfig` (all options are `=y` unless noted). It links hardware blocks to the Kconfig options and driver paths responsible for them.

| Block | Details | Kconfig / driver |
| ----- | ------- | ---------------- |
| SoC | Qualcomm MSM8226 / APQ8026, quad Cortex-A7 | `CONFIG_ARCH_MSM8226`, `arch/arm/mach-msm/` |
| GPU | Adreno 305 (KGSL) | `CONFIG_KGSL_PER_PROCESS_PAGE_TABLE` |
| Modem | Integrated PRIME | `CONFIG_MSM_PIL_PRONTO` |
| Wi-Fi / Bluetooth | Qualcomm WCNSS primo | `CONFIG_WCNSS_CORE_PRONTO`, `CONFIG_PRIMA_WLAN_11AC_HIGH_TP` |
| Storage | eMMC over SDCC | `CONFIG_MMC_SDHCI_MSM`, `CONFIG_MMC_MSM_SDC1_SUPPORT`, `CONFIG_MMC_MSM_SDC2_SUPPORT` |
| Display | 1280x800 panel, MDSS | `drivers/video/msm/mdss/` |
| Cameras | Front S5K4ECGX, rear SR130PC20; ISP CPP/CCI/CSIPHY/CSID | `CONFIG_SR130PC20`, `CONFIG_MSM_CPP`, `CONFIG_MSM_CCI`, `CONFIG_MSM_CSIPHY`, `CONFIG_MSM_CSID` |
| Audio | WCD9306 codec + MAX98504 amp, QDSP6V2 | `CONFIG_SND_SOC_WCD9306`, `CONFIG_SND_SOC_MAX98504`, `CONFIG_SND_SOC_QDSP6V2`, `CONFIG_SND_SOC_MSM8226` |
| IR receiver | MC96FR116 | `CONFIG_IR_REMOCON_MC96FR116` |
| Touch | Melfas MMS252 touchscreen, Cypress CYTTSP4 keys | `CONFIG_TOUCHSCREEN_MMS252`, `CONFIG_TOUCHSCREEN_CYPRESS_CYTTSP4_I2C` |
| Power | PM8226/PM8019 PMIC, QPNP BMS fuel gauge, SMB358 charger | `CONFIG_QPNP_POWER_ON`, `CONFIG_QPNP_BMS`, `CONFIG_CHARGER_SMB358` |
| Sensors | QPNP ADC, thermal | `CONFIG_SENSORS_QPNP_ADC_VOLTAGE`, `CONFIG_SEC_THERMISTOR` |
| Connectivity | USB gadget/OTG, MUIC switch | `CONFIG_USB_GADGET`, `CONFIG_MUIC_SM5502_SUPPORT_LANHUB_TA` |
| DVFS | CPU frequency / devfreq | `CONFIG_SEC_DVFS`, `CONFIG_CPU_FREQ_MSM` |
| Board project | milletlte machine files | `CONFIG_SEC_MILLET_PROJECT` |

Items mentioned in earlier project notes but not confirmed in this defconfig were omitted; treat camera, sensor, and modem functionality as unverified until tested on hardware.

---

<a id="arabic"></a>

<div dir="rtl" lang="ar">

## العربية

## ملفات defconfig (`arch/arm/configs/`)

| الملف | الاستخدام | ملاحظات |
| ----- | --------- | ------- |
| `evolution_milletlte_defconfig` | صورة النواة العادية | يختاره `TARGET_KERNEL_CONFIG` في `BoardConfig.mk` الخاص بالجهاز. `CONFIG_LOCALVERSION=""` و`CONFIG_LOCALVERSION_AUTO=y` و`CONFIG_MODULES=y`. |
| `evolution_milletlte_recovery_defconfig` | صورة نواة الاسترداد | يختاره `TARGET_KERNEL_RECOVERY_CONFIG`. نفس إعدادات localversion/الوحدات. |
| `msm8226-sec_milletlte_defconfig` | تهيئة متغير Samsung الآمن | موجودة للبناء البديل/المرجعي؛ لا يشير إليها شجرة Evolution X. |

تندمج الملفات الثلاثة بنجاح عبر `make ARCH=arm O=<dir> <name>` — تم التحقق على جهاز التوثيق.

## خيارات تهيئة بارزة (‏من `.config` المدموج)

| الخيار | القيمة | التأثير |
| ------ | ------ | ------- |
| `CONFIG_ARCH_MSM8226` | `y` | يفعّل دعم آلة MSM8226 وقاعدة بناء DTS الخاصة بـ milletlte. |
| `CONFIG_ARCH_MSM8926_LTE` | `y` | متغير MSM8926 LTE (‏منصة مودم LTE). |
| `CONFIG_SEC_MILLETLTE_COMMON` | `y` | تهيئة آلة millet LTE المشتركة. |
| `CONFIG_MACH_MILLETLTE_OPEN` | `y` | متغير لوحة millet LTE للسوق المفتوح. |
| `CONFIG_SEC_MILLET_PROJECT` | `y` | دعم مشروع عائلة millet (‏gpiomux والشاشة والحساسات). |
| `CONFIG_MODULES` | `y` | وحدات النواة القابلة للتحميل مفعّلة. |
| `CONFIG_ANDROID` | `y` | خيارات نواة أندرويد (‏binder، logger، وغيرها). |
| `CONFIG_ANDROID_BINDER_DEVICES` | `binder,hwbinder,vndbinder` | عُقد أجهزة binder. |
| `CONFIG_ANDROID_PERSISTENT_RAM`، `CONFIG_ANDROID_RAM_CONSOLE` | `y` | ذاكرة RAM دائمة ووحدة تحكم RAM على نمط pstore لسجلات الأعطال. |
| `CONFIG_PREEMPT` | `y` | نواة قابلة للاستباق. |
| `CONFIG_HZ` | `1000` | تردد المؤقت رُفع إلى 1000 هرتز (‏commit المشروع). |
| `CONFIG_IKCONFIG`، `CONFIG_KALLSYMS`، `CONFIG_DEVTMPFS` | غير مضبوط | تهيئة النواة وproc/kallsyms/devtmpfs معطّلة في عينة defconfig الاسترداد. |
| `CONFIG_USE_OF` | `y` | دعم OpenFirmware/شجرة الأجهزة. |
| `CONFIG_BUILD_ARM_APPEND_DTB_IMAGE` | غير مضبوط | تُلحق ملفات DTB عبر سكربتات البناء وليس عبر Kbuild. |

## ملفات شجرة الأجهزة (`arch/arm/boot/dts/msm8226/`)

| DTS | سلسلة model | الغرض |
| --- | ----------- | ----- |
| `msm8926-sec-milletlte-r00.dts` | `[MILLET-LTE-OPEN] Rev-00-MTP-v1` | إصدار اللوحة 00 |
| `msm8926-sec-milletlte-r01.dts` | `[MILLET-LTE-OPEN] Rev-01-MTP-v1` | إصدار اللوحة 01 |
| `msm8926-sec-milletlte-r02.dts` | `[MILLET-LTE-OPEN] Rev-02-MTP-v1` | إصدار اللوحة 02 |
| `msm8926-sec-milletlte-r03.dts` | `[MILLET-LTE-OPEN] Rev-03-MTP-v1` | إصدار اللوحة 03 |
| `msm8926-sec-milletlte-r04.dts` | `[MILLET-LTE-OPEN] Rev-04-MTP-v1` | إصدار اللوحة 04 |

لكل `.dts` ملف `.dtsi` مرافق يحمل فروق الإصدار. وجذر `compatible` هو `qcom,msm8226-mtp` و`qcom,msm8226` و`qcom,mtp`. ويوجد ترويسة حساس كاميرا إضافية `msm8226-camera-sensor-mtp-millet_eur-r02.dtsi`.

## أجزاء تهيئة أندرويد (`android/configs/`)

`android-base.cfg` و`android-recommended.cfg` جزءا Kconfig وفق دليل تهيئة النواة الخاص بأندرويد؛ ادمجهما في defconfig الجهاز عبر:

```bash
ARCH=arm scripts/kconfig/merge_config.sh arch/arm/configs/<device>_defconfig \
    android/configs/android-base.cfg android/configs/android-recommended.cfg
```

## دعم الآلات

- `arch/arm/mach-msm/board-millet-gpiomux.c` — تكوينات GPIO mux/pin الخاصة بـ milletlte (`millet_nc_gpio_cfgs`)، تُبنى تحت `CONFIG_SEC_MILLET_PROJECT`.
- كائنات دعم مقياس الحرارة msm8226 في `arch/arm/mach-msm/Makefile`.
- توجد في شجرة المشغّلات ملفات خاصة بـ millet للشاشة (`drivers/video/msm/mdss/mdss_millet_panel.h`) وترويسات حساسات الكاميرا (`drivers/media/platform/msm/camera_v2/sensor/*millet*`).

## خريطة دعم العتاد

تربط الخريطة التالية كتل العتاد بخيارات Kconfig ومسارات المشغّلات المسؤولة عنها. تم التحقق منها مقابل `evolution_milletlte_defconfig` (‏كل الخيارات `=y` ما لم يُذكر خلاف ذلك).

| الكتلة | التفاصيل | Kconfig / المشغّل |
| ------ | --------- | ----------------- |
| SoC | Qualcomm MSM8226 / APQ8026، quad Cortex-A7 | `CONFIG_ARCH_MSM8226`، `arch/arm/mach-msm/` |
| GPU | Adreno 305 (‏KGSL) | `CONFIG_KGSL_PER_PROCESS_PAGE_TABLE` |
| Modem | مدمج PRIME | `CONFIG_MSM_PIL_PRONTO` |
| Wi-Fi / Bluetooth | Qualcomm WCNSS primo | `CONFIG_WCNSS_CORE_PRONTO`، `CONFIG_PRIMA_WLAN_11AC_HIGH_TP` |
| التخزين | eMMC عبر SDCC | `CONFIG_MMC_SDHCI_MSM`، `CONFIG_MMC_MSM_SDC1_SUPPORT`، `CONFIG_MMC_MSM_SDC2_SUPPORT` |
| الشاشة | لوحة 1280x800، MDSS | `drivers/video/msm/mdss/` |
| الكاميرات | أمامية S5K4ECGX، خلفية SR130PC20؛ ‏ISP CPP/CCI/CSIPHY/CSID | `CONFIG_SR130PC20`، `CONFIG_MSM_CPP`، `CONFIG_MSM_CCI`، `CONFIG_MSM_CSIPHY`، `CONFIG_MSM_CSID` |
| الصوت | مرمّز WCD9306 + مضخم MAX98504، QDSP6V2 | `CONFIG_SND_SOC_WCD9306`، `CONFIG_SND_SOC_MAX98504`، `CONFIG_SND_SOC_QDSP6V2`، `CONFIG_SND_SOC_MSM8226` |
| مستقبل IR | MC96FR116 | `CONFIG_IR_REMOCON_MC96FR116` |
| اللمس | شاشة لمس Melfas MMS252، أزرار سعة Cypress CYTTSP4 | `CONFIG_TOUCHSCREEN_MMS252`، `CONFIG_TOUCHSCREEN_CYPRESS_CYTTSP4_I2C` |
| الطاقة | PMIC PM8226/PM8019، عدّاد وقود QPNP BMS، شاحن SMB358 | `CONFIG_QPNP_POWER_ON`، `CONFIG_QPNP_BMS`، `CONFIG_CHARGER_SMB358` |
| الحساسات | QPNP ADC، حراري | `CONFIG_SENSORS_QPNP_ADC_VOLTAGE`، `CONFIG_SEC_THERMISTOR` |
| الاتصال | USB gadget/OTG، مفتاح MUIC | `CONFIG_USB_GADGET`، `CONFIG_MUIC_SM5502_SUPPORT_LANHUB_TA` |
| DVFS | تردد المعالج / devfreq | `CONFIG_SEC_DVFS`، `CONFIG_CPU_FREQ_MSM` |
| مشروع اللوحة | ملفات آلة milletlte | `CONFIG_SEC_MILLET_PROJECT` |

حُذفت بنود ذكرتها ملاحظات المشروع السابقة ولم تتأكد في هذا الـ defconfig؛ وعامل وظائف الكاميرا والحساسات والمودم كغير متحققة حتى اختبارها على عتاد فعلي.

</div>
