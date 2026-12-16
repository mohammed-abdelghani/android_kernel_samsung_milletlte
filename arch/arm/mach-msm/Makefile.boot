# MSM8226 — Samsung Galaxy Tab 4 8.0 LTE (milletlte, SM-T335)
# This kernel tree is focused on a single device: milletlte only.

   zreladdr-$(CONFIG_ARCH_MSM8226)	:= 0x00008000

dtb-$(CONFIG_ARCH_MSM8226)	+= msm8926-sec-milletlte-r00.dtb
dtb-$(CONFIG_ARCH_MSM8226)	+= msm8926-sec-milletlte-r01.dtb
dtb-$(CONFIG_ARCH_MSM8226)	+= msm8926-sec-milletlte-r02.dtb
dtb-$(CONFIG_ARCH_MSM8226)	+= msm8926-sec-milletlte-r03.dtb
dtb-$(CONFIG_ARCH_MSM8226)	+= msm8926-sec-milletlte-r04.dtb
