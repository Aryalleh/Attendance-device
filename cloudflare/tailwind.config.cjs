// SPDX-License-Identifier: PolyForm-Noncommercial-1.0.0
// Copyright (c) 2026 Aryalleh (https://github.com/Aryalleh)
// Required Notice: keep this header in all copies. Noncommercial use only; see LICENSE and NOTICE. [id: 16a4767f-1c33-4c6a-8ed2-4b2d810d1f93]
// Utilities for the pages built from the UX Pilot SecureEntry designs (the designs use Tailwind classes).
// `important: ".se"` scopes them under an element with class "se", so they win over the older style.css
// on pages that still use it. Preflight is built separately (tailwind.base.config.cjs).
module.exports = {
  content: ["./src/**/*.ts"],
  important: ".se",
  corePlugins: { preflight: false },
  theme: { extend: {} },
};
