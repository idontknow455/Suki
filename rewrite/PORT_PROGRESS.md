# Suki Blood rewrite progress

Updated: 2026-12-24T22:49:48.997476Z
Classes rewritten: 57
Fully translated (0 todo): 0
Functions translated: 25
Functions still TODO: 926

| Class | Kind | Fields | Methods | Translated | TODO | File |
|---|---|---:|---:|---:|---:|---|
| EditorBackend | android | 0 | 0 | 0 | 0 | rewrite\blood\EditorBackend.blood |
| NativeGuardBridge | pure | 0 | 0 | 0 | 0 | rewrite\blood\NativeGuardBridge.blood |
| ScriptInfo | pure | 10 | 0 | 0 | 0 | rewrite\blood\ScriptInfo.blood |
| SuiteRegistrar | pure | 6 | 0 | 0 | 0 | rewrite\blood\SuiteRegistrar.blood |
| ProfileSheetAction | android | 1 | 1 | 0 | 1 | rewrite\blood\ProfileSheetAction.blood |
| RotoOpacitySliderHelper | android | 0 | 1 | 0 | 1 | rewrite\blood\RotoOpacitySliderHelper.blood |
| SkipButtonLongPress | pure | 1 | 1 | 0 | 1 | rewrite\blood\SkipButtonLongPress.blood |
| ThemeColorSettingsCompose | android | 0 | 1 | 0 | 1 | rewrite\blood\ThemeColorSettingsCompose.blood |
| AuthConfig | android | 10 | 2 | 0 | 2 | rewrite\blood\AuthConfig.blood |
| LayerStyleComposeBridge | android | 0 | 2 | 0 | 2 | rewrite\blood\LayerStyleComposeBridge.blood |
| MoveStyleSettingsCompose | android | 0 | 2 | 0 | 2 | rewrite\blood\MoveStyleSettingsCompose.blood |
| NativeIdentity | android | 2 | 3 | 1 | 2 | rewrite\blood\NativeIdentity.blood |
| SkipButtonClick | pure | 5 | 2 | 0 | 2 | rewrite\blood\SkipButtonClick.blood |
| SuiteOnClick | pure | 1 | 2 | 0 | 2 | rewrite\blood\SuiteOnClick.blood |
| KfGlOverlayRenderer | android | 78 | 3 | 0 | 3 | rewrite\blood\KfGlOverlayRenderer.blood |
| LuminarEngine | android | 1 | 4 | 1 | 3 | rewrite\blood\LuminarEngine.blood |
| MainActivity | activity | 0 | 3 | 0 | 3 | rewrite\blood\MainActivity.blood |
| PreRenderCacheManager | pure | 0 | 3 | 0 | 3 | rewrite\blood\PreRenderCacheManager.blood |
| PreviewSyncController | pure | 0 | 3 | 0 | 3 | rewrite\blood\PreviewSyncController.blood |
| RotoImageHelper | android | 1 | 3 | 0 | 3 | rewrite\blood\RotoImageHelper.blood |
| ToolIcons | android | 5 | 3 | 0 | 3 | rewrite\blood\ToolIcons.blood |
| TransformMovePanelCompose | android | 0 | 3 | 0 | 3 | rewrite\blood\TransformMovePanelCompose.blood |
| ProjectCompatMigrator | pure | 0 | 5 | 1 | 4 | rewrite\blood\ProjectCompatMigrator.blood |
| FirebaseAuthRestClient | android | 5 | 5 | 0 | 5 | rewrite\blood\FirebaseAuthRestClient.blood |
| KeyframeDragHelper | android | 0 | 5 | 0 | 5 | rewrite\blood\KeyframeDragHelper.blood |
| PlaybackScrubHelper | android | 2 | 5 | 0 | 5 | rewrite\blood\PlaybackScrubHelper.blood |
| AccountPolicy | pure | 19 | 8 | 2 | 6 | rewrite\blood\AccountPolicy.blood |
| CreditsBridge | android | 4 | 7 | 1 | 6 | rewrite\blood\CreditsBridge.blood |
| LuminarCutFix | android | 16 | 6 | 0 | 6 | rewrite\blood\LuminarCutFix.blood |
| MoveStyleManager | android | 1 | 6 | 0 | 6 | rewrite\blood\MoveStyleManager.blood |
| WaveSharpnessHelper | pure | 0 | 6 | 0 | 6 | rewrite\blood\WaveSharpnessHelper.blood |
| PreExportAudioHelper | android | 1 | 9 | 0 | 9 | rewrite\blood\PreExportAudioHelper.blood |
| AzMarqueeTextView | android | 21 | 11 | 0 | 11 | rewrite\blood\AzMarqueeTextView.blood |
| PanelLayoutPersistence | android | 2 | 11 | 0 | 11 | rewrite\blood\PanelLayoutPersistence.blood |
| FrameStepManager | android | 5 | 14 | 1 | 13 | rewrite\blood\FrameStepManager.blood |
| TsukiUiKit | android | 0 | 13 | 0 | 13 | rewrite\blood\TsukiUiKit.blood |
| LuminarPanel | android | 3 | 14 | 0 | 14 | rewrite\blood\LuminarPanel.blood |
| SecureAuthStore | android | 22 | 14 | 0 | 14 | rewrite\blood\SecureAuthStore.blood |
| ExportCacheManager | android | 7 | 15 | 0 | 15 | rewrite\blood\ExportCacheManager.blood |
| KfScriptRunner | android | 15 | 18 | 3 | 15 | rewrite\blood\KfScriptRunner.blood |
| KfTimelinePanelHelper | android | 116 | 15 | 0 | 15 | rewrite\blood\KfTimelinePanelHelper.blood |
| ExportCodecCompatHelper | android | 1 | 19 | 0 | 19 | rewrite\blood\ExportCodecCompatHelper.blood |
| KfTransformOverlayHelper | android | 78 | 21 | 1 | 20 | rewrite\blood\KfTransformOverlayHelper.blood |
| LandscapeIdlePanel | android | 2 | 24 | 2 | 22 | rewrite\blood\LandscapeIdlePanel.blood |
| KfScriptHost | pure | 7 | 25 | 2 | 23 | rewrite\blood\KfScriptHost.blood |
| AccountPolicyManager | android | 10 | 27 | 2 | 25 | rewrite\blood\AccountPolicyManager.blood |
| TelegramGateOverlay | android | 10 | 26 | 0 | 26 | rewrite\blood\TelegramGateOverlay.blood |
| LayerStyleManager | pure | 4 | 32 | 1 | 31 | rewrite\blood\LayerStyleManager.blood |
| PickWhipManager | android | 10 | 32 | 1 | 31 | rewrite\blood\PickWhipManager.blood |
| LuminarTools | android | 28 | 33 | 1 | 32 | rewrite\blood\LuminarTools.blood |
| ThemeColorManager | android | 7 | 41 | 3 | 38 | rewrite\blood\ThemeColorManager.blood |
| KfScriptManager | android | 13 | 39 | 0 | 39 | rewrite\blood\KfScriptManager.blood |
| MotionBlurLayerManager | pure | 6 | 40 | 0 | 40 | rewrite\blood\MotionBlurLayerManager.blood |
| AzScriptsOverlay | android | 81 | 62 | 0 | 62 | rewrite\blood\AzScriptsOverlay.blood |
| KfScriptApi | android | 4 | 64 | 0 | 64 | rewrite\blood\KfScriptApi.blood |
| TsukiPresetEffectsHelper | android | 7 | 70 | 1 | 69 | rewrite\blood\TsukiPresetEffectsHelper.blood |
| KfScriptUi | android | 47 | 167 | 1 | 166 | rewrite\blood\KfScriptUi.blood |