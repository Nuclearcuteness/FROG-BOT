package android.support.v4.media;

import android.media.Rating;

/* renamed from: android.support.v4.media.d */
/* loaded from: classes3.dex */
public abstract class AbstractC6031d {
    /* renamed from: a */
    public static float m9914a(Rating rating) {
        return rating.getPercentRating();
    }

    /* renamed from: b */
    public static int m9915b(Rating rating) {
        return rating.getRatingStyle();
    }

    /* renamed from: c */
    public static float m9916c(Rating rating) {
        return rating.getStarRating();
    }

    /* renamed from: d */
    public static boolean m9917d(Rating rating) {
        return rating.hasHeart();
    }

    /* renamed from: e */
    public static boolean m9918e(Rating rating) {
        return rating.isRated();
    }

    /* renamed from: f */
    public static boolean m9919f(Rating rating) {
        return rating.isThumbUp();
    }

    /* renamed from: g */
    public static Rating m9920g(boolean z8) {
        return Rating.newHeartRating(z8);
    }

    /* renamed from: h */
    public static Rating m9921h(float f8) {
        return Rating.newPercentageRating(f8);
    }

    /* renamed from: i */
    public static Rating m9922i(int i8, float f8) {
        return Rating.newStarRating(i8, f8);
    }

    /* renamed from: j */
    public static Rating m9923j(boolean z8) {
        return Rating.newThumbRating(z8);
    }

    /* renamed from: k */
    public static Rating m9924k(int i8) {
        return Rating.newUnratedRating(i8);
    }
}
