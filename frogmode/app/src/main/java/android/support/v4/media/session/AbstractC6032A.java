package android.support.v4.media.session;

import android.media.session.PlaybackState;
import android.os.Bundle;
import java.util.List;

/* renamed from: android.support.v4.media.session.A */
/* loaded from: classes3.dex */
public abstract class AbstractC6032A {
    /* renamed from: a */
    public static void m9925a(PlaybackState.Builder builder, PlaybackState.CustomAction customAction) {
        builder.addCustomAction(customAction);
    }

    /* renamed from: b */
    public static PlaybackState.CustomAction m9926b(PlaybackState.CustomAction.Builder builder) {
        return builder.build();
    }

    /* renamed from: c */
    public static PlaybackState m9927c(PlaybackState.Builder builder) {
        return builder.build();
    }

    /* renamed from: d */
    public static PlaybackState.Builder m9928d() {
        return new PlaybackState.Builder();
    }

    /* renamed from: e */
    public static PlaybackState.CustomAction.Builder m9929e(String str, CharSequence charSequence, int i8) {
        return new PlaybackState.CustomAction.Builder(str, charSequence, i8);
    }

    /* renamed from: f */
    public static String m9930f(PlaybackState.CustomAction customAction) {
        return customAction.getAction();
    }

    /* renamed from: g */
    public static long m9931g(PlaybackState playbackState) {
        return playbackState.getActions();
    }

    /* renamed from: h */
    public static long m9932h(PlaybackState playbackState) {
        return playbackState.getActiveQueueItemId();
    }

    /* renamed from: i */
    public static long m9933i(PlaybackState playbackState) {
        return playbackState.getBufferedPosition();
    }

    /* renamed from: j */
    public static List<PlaybackState.CustomAction> m9934j(PlaybackState playbackState) {
        return playbackState.getCustomActions();
    }

    /* renamed from: k */
    public static CharSequence m9935k(PlaybackState playbackState) {
        return playbackState.getErrorMessage();
    }

    /* renamed from: l */
    public static Bundle m9936l(PlaybackState.CustomAction customAction) {
        return customAction.getExtras();
    }

    /* renamed from: m */
    public static int m9937m(PlaybackState.CustomAction customAction) {
        return customAction.getIcon();
    }

    /* renamed from: n */
    public static long m9938n(PlaybackState playbackState) {
        return playbackState.getLastPositionUpdateTime();
    }

    /* renamed from: o */
    public static CharSequence m9939o(PlaybackState.CustomAction customAction) {
        return customAction.getName();
    }

    /* renamed from: p */
    public static float m9940p(PlaybackState playbackState) {
        return playbackState.getPlaybackSpeed();
    }

    /* renamed from: q */
    public static long m9941q(PlaybackState playbackState) {
        return playbackState.getPosition();
    }

    /* renamed from: r */
    public static int m9942r(PlaybackState playbackState) {
        return playbackState.getState();
    }

    /* renamed from: s */
    public static void m9943s(PlaybackState.Builder builder, long j8) {
        builder.setActions(j8);
    }

    /* renamed from: t */
    public static void m9944t(PlaybackState.Builder builder, long j8) {
        builder.setActiveQueueItemId(j8);
    }

    /* renamed from: u */
    public static void m9945u(PlaybackState.Builder builder, long j8) {
        builder.setBufferedPosition(j8);
    }

    /* renamed from: v */
    public static void m9946v(PlaybackState.Builder builder, CharSequence charSequence) {
        builder.setErrorMessage(charSequence);
    }

    /* renamed from: w */
    public static void m9947w(PlaybackState.CustomAction.Builder builder, Bundle bundle) {
        builder.setExtras(bundle);
    }

    /* renamed from: x */
    public static void m9948x(PlaybackState.Builder builder, int i8, long j8, float f8, long j9) {
        builder.setState(i8, j8, f8, j9);
    }
}
