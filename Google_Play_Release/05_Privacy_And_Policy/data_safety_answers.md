# Google Play Data Safety Form — Exact Answers

Use these verified answers in **Play Console → App content → Data safety** (based on our zero-permission, zero-network-SDK dependency audit):

| Question | Answer |
|---|---|
| Does your app collect or share any of the required user data types? | **No** |
| Is all user data encrypted in transit? | **N/A** (no data transmitted) |
| Do you provide a way for users to request data deletion? | **N/A** (no remote data; uninstall/clear storage deletes local preferences) |
| Does your app contain ads? | **No** |
| Does your app use third-party analytics / crash SDKs? | **No** |
| Does your app request `INTERNET` permission? | **No** |

*(Note: AndroidX Core automatically includes the internal signature-level self-protection permission `DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`. It is NOT a user/runtime/system permission and does NOT require any Play Console permission declaration.)*
