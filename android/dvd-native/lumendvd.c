/*
 * lumendvd – minimal JNI bridge to libdvdnav for Lumen.
 *
 * Exposes exactly what the Kotlin DVD driver (app.lumen.core.DvdNative)
 * needs: block reading into a direct ByteBuffer (zero-copy), VM navigation,
 * menu button geometry, NAV-packet PTS (for discontinuity cuts) and the
 * title/chapter tables.  Discs open from a path, or from a file descriptor:
 * ISO images picked through Android's Storage Access Framework have no path,
 * so the bridge opens /proc/self/fd/<dup> – our own descriptor, readable
 * with no storage permission.  (libdvdread's stream callbacks only work when
 * libdvdcss is present, so they can't be used here.)
 */
#include <jni.h>
#include <stdint.h>
#include <stdlib.h>
#include <string.h>
#include <unistd.h>
#include <stdio.h>
#include <dvdnav/dvdnav.h>

#define FN(name) Java_app_lumen_core_DvdNative_##name

typedef struct {
    dvdnav_t *nav;
    int fd;                  /* our dup of the caller's descriptor, -1 when opened by path */
} handle_t;

static handle_t *H(jlong h) { return (handle_t *)(intptr_t)h; }

static jlong finish_open(handle_t *h, dvdnav_status_t st) {
    if (st != DVDNAV_STATUS_OK || !h->nav) { free(h); return 0; }
    dvdnav_set_readahead_flag(h->nav, 1);
    dvdnav_set_PGC_positioning_flag(h->nav, 1);
    dvdnav_menu_language_select(h->nav, "en");
    dvdnav_audio_language_select(h->nav, "en");
    dvdnav_spu_language_select(h->nav, "en");
    return (jlong)(intptr_t)h;
}

JNIEXPORT jlong JNICALL FN(openPath)(JNIEnv *env, jclass c, jstring path) {
    handle_t *h = calloc(1, sizeof *h);
    h->fd = -1;
    const char *p = (*env)->GetStringUTFChars(env, path, NULL);
    dvdnav_status_t st = dvdnav_open(&h->nav, p);
    (*env)->ReleaseStringUTFChars(env, path, p);
    return finish_open(h, st);
}

JNIEXPORT jlong JNICALL FN(openFd)(JNIEnv *env, jclass c, jint fd) {
    handle_t *h = calloc(1, sizeof *h);
    h->fd = dup(fd);                                  /* we own our copy for the session's lifetime */
    if (h->fd < 0) { free(h); return 0; }
    char path[64];
    snprintf(path, sizeof path, "/proc/self/fd/%d", h->fd);
    dvdnav_status_t st = dvdnav_open(&h->nav, path);
    if (st != DVDNAV_STATUS_OK) { close(h->fd); }
    return finish_open(h, st);
}

JNIEXPORT void JNICALL FN(close)(JNIEnv *env, jclass c, jlong hh) {
    handle_t *h = H(hh);
    if (!h) return;
    if (h->nav) dvdnav_close(h->nav);
    if (h->fd >= 0) close(h->fd);
    free(h);
}

/** Returns the event code, or -1 on error; [buf] (direct, ≥ 2048 bytes) receives the block or event struct. */
JNIEXPORT jint JNICALL FN(nextBlock)(JNIEnv *env, jclass c, jlong hh, jobject buf) {
    uint8_t *b = (*env)->GetDirectBufferAddress(env, buf);
    int32_t ev = 0, len = 0;
    if (!b || dvdnav_get_next_block(H(hh)->nav, b, &ev, &len) != DVDNAV_STATUS_OK) return -1;
    return ev;
}

JNIEXPORT jint JNICALL FN(stillSkip)(JNIEnv *env, jclass c, jlong h) { return dvdnav_still_skip(H(h)->nav); }
JNIEXPORT jint JNICALL FN(waitSkip)(JNIEnv *env, jclass c, jlong h) { return dvdnav_wait_skip(H(h)->nav); }
JNIEXPORT jint JNICALL FN(menuCall)(JNIEnv *env, jclass c, jlong h, jint m) { return dvdnav_menu_call(H(h)->nav, (DVDMenuID_t)m); }
JNIEXPORT jint JNICALL FN(titlePlay)(JNIEnv *env, jclass c, jlong h, jint t) { return dvdnav_title_play(H(h)->nav, t); }
JNIEXPORT jint JNICALL FN(partPlay)(JNIEnv *env, jclass c, jlong h, jint t, jint p) { return dvdnav_part_play(H(h)->nav, t, p); }
JNIEXPORT jint JNICALL FN(nextPg)(JNIEnv *env, jclass c, jlong h) { return dvdnav_next_pg_search(H(h)->nav); }
JNIEXPORT jint JNICALL FN(prevPg)(JNIEnv *env, jclass c, jlong h) { return dvdnav_prev_pg_search(H(h)->nav); }
JNIEXPORT jint JNICALL FN(goUp)(JNIEnv *env, jclass c, jlong h) { return dvdnav_go_up(H(h)->nav); }
JNIEXPORT jint JNICALL FN(timeSearch)(JNIEnv *env, jclass c, jlong h, jlong t90k) { return dvdnav_time_search(H(h)->nav, (uint64_t)t90k); }
JNIEXPORT jlong JNICALL FN(currentTime)(JNIEnv *env, jclass c, jlong h) { return (jlong)dvdnav_get_current_time(H(h)->nav); }

JNIEXPORT jint JNICALL FN(titles)(JNIEnv *env, jclass c, jlong h) {
    int32_t n = 0; dvdnav_get_number_of_titles(H(h)->nav, &n); return n;
}

/** [title, part] – title 0 means a menu is playing. */
JNIEXPORT jintArray JNICALL FN(position)(JNIEnv *env, jclass c, jlong h) {
    int32_t t = 0, p = 0; dvdnav_current_title_info(H(h)->nav, &t, &p);
    jint v[2] = {t, p}; jintArray a = (*env)->NewIntArray(env, 2); (*env)->SetIntArrayRegion(env, a, 0, 2, v); return a;
}

/** Chapter end times then total duration, in 90 kHz ticks. */
JNIEXPORT jlongArray JNICALL FN(chapters)(JNIEnv *env, jclass c, jlong h, jint title) {
    uint64_t *times = NULL, dur = 0;
    uint32_t n = dvdnav_describe_title_chapters(H(h)->nav, title, &times, &dur);
    jlongArray a = (*env)->NewLongArray(env, (jsize)n + 1);
    for (uint32_t i = 0; i < n; i++) { jlong v = (jlong)times[i]; (*env)->SetLongArrayRegion(env, a, (jsize)i, 1, &v); }
    jlong d = (jlong)dur; (*env)->SetLongArrayRegion(env, a, (jsize)n, 1, &d);
    free(times);
    return a;
}

JNIEXPORT jboolean JNICALL FN(inMenu)(JNIEnv *env, jclass c, jlong h) {
    return dvdnav_is_domain_vmgm(H(h)->nav) || dvdnav_is_domain_vtsm(H(h)->nav);
}

/** Menu buttons as [n, x0, y0, x1, y1]*, plus the selected button as the last element. */
JNIEXPORT jintArray JNICALL FN(buttons)(JNIEnv *env, jclass c, jlong hh) {
    dvdnav_t *nav = H(hh)->nav;
    pci_t *pci = dvdnav_get_current_nav_pci(nav);
    jint v[36 * 5 + 1]; int n = 0;
    if (pci) for (int b = 1; b <= 36; b++) {
        dvdnav_highlight_area_t hl;
        if (dvdnav_get_highlight_area(pci, b, 0, &hl) != DVDNAV_STATUS_OK) break;
        if (hl.ex > hl.sx && hl.ey > hl.sy) { v[n++] = b; v[n++] = hl.sx; v[n++] = hl.sy; v[n++] = hl.ex; v[n++] = hl.ey; }
    }
    int32_t cur = 0; dvdnav_get_current_highlight(nav, &cur); v[n++] = cur;
    jintArray a = (*env)->NewIntArray(env, n); (*env)->SetIntArrayRegion(env, a, 0, n, v); return a;
}

/** 0 up, 1 down, 2 left, 3 right, 4 activate, 5 select(n), 6 mouse select(x,y), 7 mouse activate(x,y). */
JNIEXPORT jint JNICALL FN(button)(JNIEnv *env, jclass c, jlong hh, jint op, jint a, jint b) {
    dvdnav_t *nav = H(hh)->nav;
    pci_t *pci = dvdnav_get_current_nav_pci(nav);
    if (!pci) return DVDNAV_STATUS_ERR;
    switch (op) {
        case 0: return dvdnav_upper_button_select(nav, pci);
        case 1: return dvdnav_lower_button_select(nav, pci);
        case 2: return dvdnav_left_button_select(nav, pci);
        case 3: return dvdnav_right_button_select(nav, pci);
        case 4: return dvdnav_button_activate(nav, pci);
        case 5: return dvdnav_button_select(nav, pci, a);
        case 6: return dvdnav_mouse_select(nav, pci, a, b);
        case 7: return dvdnav_mouse_activate(nav, pci, a, b);
    }
    return DVDNAV_STATUS_ERR;
}

/** [vobu_s_ptm, vobu_e_ptm] of the current NAV pack (90 kHz), for PTS-discontinuity detection. */
JNIEXPORT jlongArray JNICALL FN(vobuPtm)(JNIEnv *env, jclass c, jlong h) {
    pci_t *pci = dvdnav_get_current_nav_pci(H(h)->nav);
    jlong v[2] = {pci ? (jlong)pci->pci_gi.vobu_s_ptm : -1, pci ? (jlong)pci->pci_gi.vobu_e_ptm : -1};
    jlongArray a = (*env)->NewLongArray(env, 2); (*env)->SetLongArrayRegion(env, a, 0, 2, v); return a;
}

/** [width, height, aspect code (0 = 4:3, 3 = 16:9)] */
JNIEXPORT jintArray JNICALL FN(video)(JNIEnv *env, jclass c, jlong h) {
    uint32_t w = 720, hh = 480; dvdnav_get_video_resolution(H(h)->nav, &w, &hh);
    jint v[3] = {(jint)w, (jint)hh, dvdnav_get_video_aspect(H(h)->nav)};
    jintArray a = (*env)->NewIntArray(env, 3); (*env)->SetIntArrayRegion(env, a, 0, 3, v); return a;
}

JNIEXPORT jstring JNICALL FN(discTitle)(JNIEnv *env, jclass c, jlong h) {
    const char *t = NULL;
    if (dvdnav_get_title_string(H(h)->nav, &t) != DVDNAV_STATUS_OK || !t) t = "";
    return (*env)->NewStringUTF(env, t);
}
