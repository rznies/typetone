# ✨ TypeTune - Quick Start Guide for Demo

## 🚀 5-Minute Setup for Hackathon Demo

---

## 📱 Step 1: Install the APK

**APK Location:** `app/build/outputs/apk/debug/app-debug.apk` (24.5 MB)

### Installation Methods:

**Option A: Via USB (Recommended)**

```bash
adb install app/build/outputs/apk/debug/app-debug.apk
```

**Option B: Direct Transfer**

1. Copy APK to device
2. Open file manager
3. Tap APK file
4. Allow "Install from unknown sources" if prompted
5. Install

---

## ⚙️ Step 2: First-Time Setup (CRITICAL!)

### 2.1 Launch the App

- Find "TypeTune" app icon
- Tap to open
- You'll see the main model management screen

### 2.2 Download the AI Model

**THIS IS REQUIRED BEFORE TYPETUNE WILL WORK!**

1. **Tap the "Models" button** (top-right of the screen)
2. **Find "Qwen 2.5 0.5B Instruct Q6_K"**
3. **Tap "Download"**
    - Size: 374 MB
    - Time: 2-5 minutes on WiFi
    - Progress bar will show download status
4. **Wait for "Downloaded" status**

### 2.3 Load the Model

1. **After download completes, tap "Load"**
2. **Wait 5-10 seconds** for model to load into memory
3. **Look for "✓ Currently Loaded"** status

**⚠️ WITHOUT THIS STEP, TYPETUNE WILL SHOW AN ERROR!**

---

## 🎯 Step 3: Demo TypeTune

### Test in Any App with Text Selection

**Best Apps to Demo:**

- Notes app (simplest)
- Chrome browser
- Messages
- Email apps
- Any text editor

### Demo Steps:

1. **Open a test app** (e.g., Notes)

2. **Type or paste some text** to rewrite:
   ```
   hey can u help me with this thing i need it done asap thanks
   ```

3. **Select the text** (long-press, then drag to select all)

4. **Look for "✨ Tune" in the menu**
    - On some devices: Three-dot menu → "✨ Tune"
    - On others: Direct button in selection toolbar
    - May appear as "Share" → "✨ Tune"

5. **Tap "✨ Tune"**
    - A dialog window appears
    - Your selected text is shown
    - Edit if needed

6. **Tap "TUNE & REPLACE"**
    - Progress bar appears
    - AI processes the text (2-5 seconds)
    - Original text is automatically replaced with polished version

7. **See the result:**
   ```
   Could you please help me with this? I need it completed as soon as possible. Thank you.
   ```

---

## 🎬 Demo Script (90 Seconds)

### Opening (15s)

> "Hi, I'm presenting TypeTune - a native Android text polishing utility that uses on-device AI to
improve your writing anywhere, instantly."

### Demo (60s)

1. **Open Notes app**
   > "Let me show you. I'll type a casual message..."

2. **Type poorly formatted text**
   ```
   hey team the meeting is at 3pm dont forget ur laptops also we need to discuss the budget stuff ok bye
   ```

3. **Select text**
   > "Now I just select the text like normal..."

4. **Tap ✨ Tune**
   > "And tap 'Tune' from the menu..."

5. **Show dialog**
   > "A floating dialog appears with my text..."

6. **Tap TUNE & REPLACE**
   > "I tap 'Tune & Replace', and..."

7. **Show result**
   > "The AI instantly rewrites it to be professional and grammatically correct!"
   ```
   Hello team, the meeting is scheduled for 3 PM. Please don't forget to bring your laptops. We also need to discuss budget matters. Thank you.
   ```

### Technical Highlight (15s)

> "What's unique? It's 100% on-device using the RunAnywhere SDK with Qwen 2.5 - no internet needed
after setup, complete privacy, and it works with ANY app that supports text selection!"

---

## 🧪 Test Cases for Demo

### Easy Win:

```
Input:  "cant do this rn maybe tmrw"
Output: "I cannot do this right now. Perhaps tomorrow?"
```

### Grammar Fix:

```
Input:  "they was going to the store yesterday"
Output: "They were going to the store yesterday."
```

### Professional Tone:

```
Input:  "yo dude when r u gonna send me that report"
Output: "Hello, when will you send me that report?"
```

### Complex Sentence:

```
Input:  "so basically what im trying to say is that we should probably consider maybe looking into the new system"
Output: "What I'm trying to convey is that we should consider investigating the new system."
```

---

## 🚨 Troubleshooting

### Problem: "✨ Tune" doesn't appear

**Solutions:**

- Make sure text is actually selected
- Try three-dot menu (⋮) → Look for "✨ Tune"
- Try long-press on selected text
- Some apps: Tap "Share" → Look for "✨ Tune"

### Problem: Error message "Failed to process text"

**Solution:**

- Open TypeTune app
- Go to Models → Load the model
- Make sure "✓ Currently Loaded" appears
- Try again

### Problem: Very slow processing

**Solutions:**

- First run is slower (model warm-up)
- Reduce text length
- Close other apps to free memory
- Device may be lower-spec (still works, just slower)

### Problem: App crashes

**Solutions:**

- Ensure at least 2GB RAM available
- Close other memory-heavy apps
- Restart device
- Try shorter text first

---

## 🎯 Key Features to Highlight

1. **Native Android Integration**
    - Works everywhere (Notes, Chrome, Messages, etc.)
    - Standard PROCESS_TEXT intent
    - No need to copy/paste manually

2. **On-Device AI**
    - 100% privacy (nothing sent to cloud)
    - Works offline (after model download)
    - Uses RunAnywhere SDK with Qwen 2.5

3. **Smart Replacement**
    - Automatic text replacement in editable fields
    - Clipboard copy for read-only text
    - Preserves original meaning

4. **Professional Quality**
    - Fixes grammar and spelling
    - Improves clarity and tone
    - Professional formatting

5. **User-Friendly**
    - Material Design 3 interface
    - Visual progress feedback
    - Error handling with clear messages

---

## 📊 Technical Specs (For Q&A)

| Aspect | Details |
|--------|---------|
| **SDK** | RunAnywhere Kotlin SDK v0.1.2-alpha |
| **Model** | Qwen 2.5 0.5B Instruct Q6_K (374 MB) |
| **Processing** | 100% on-device, no cloud |
| **Speed** | 2-10 seconds (device dependent) |
| **RAM Usage** | 100-500 MB during inference |
| **Supported OS** | Android 7.0+ (API 24+) |
| **Architecture** | ARM64 (arm64-v8a) |
| **Privacy** | Complete - no data leaves device |

---

## 🎁 Unique Selling Points

1. **Privacy-First:** All processing happens on-device
2. **Universal:** Works in ANY app with text selection
3. **Fast:** 2-10 second processing time
4. **Smart:** Context-aware professional rewriting
5. **Native:** Integrated with Android system
6. **Offline:** No internet after initial setup
7. **Professional:** Production-ready code quality

---

## 📝 Pre-Demo Checklist

- [ ] Model downloaded (374 MB)
- [ ] Model loaded (shows "✓ Currently Loaded")
- [ ] Test in Notes app successful
- [ ] Test in browser successful
- [ ] Prepare 2-3 demo sentences
- [ ] Device has sufficient battery
- [ ] Device has good performance (not lagging)
- [ ] Backup device ready (if available)

---

## ⏱️ Timeline

- **00:00** - Install APK
- **00:30** - Open app, start model download
- **03:00** - Download completes
- **03:10** - Load model
- **03:20** - Test in Notes app
- **04:00** - Practice demo flow
- **05:00** - READY FOR DEMO! 🚀

---

## 🏆 Success Criteria

**You know it's working when:**
✅ "✨ Tune" appears in text selection menu  
✅ Dialog opens with your text  
✅ Button says "TUNE & REPLACE"  
✅ Progress bar shows while processing  
✅ Text is automatically replaced with improved version  
✅ Works in multiple apps

**DEMO READY!** 🎯✨🚀
