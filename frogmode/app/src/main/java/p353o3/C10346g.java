package p353o3;

import android.text.Layout;
import p159S4.AbstractC4069E1;
import p190W1.C5213a;

/* renamed from: o3.g */
/* loaded from: classes3.dex */
public final class C10346g {

    /* renamed from: c */
    public CharSequence f44184c;

    /* renamed from: a */
    public long f44182a = 0;

    /* renamed from: b */
    public long f44183b = 0;

    /* renamed from: d */
    public int f44185d = 2;

    /* renamed from: e */
    public float f44186e = -3.4028235E38f;

    /* renamed from: f */
    public int f44187f = 1;

    /* renamed from: g */
    public int f44188g = 0;

    /* renamed from: h */
    public float f44189h = -3.4028235E38f;

    /* renamed from: i */
    public int f44190i = Integer.MIN_VALUE;

    /* renamed from: j */
    public float f44191j = 1.0f;

    /* renamed from: k */
    public int f44192k = Integer.MIN_VALUE;

    /* JADX WARN: Code restructure failed: missing block: B:52:0x0075, code lost:
    
        if (r5 == 0) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0075  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C5213a m16564a() {
        Layout.Alignment alignment;
        float f8;
        CharSequence charSequence;
        float f9 = this.f44189h;
        float f10 = -3.4028235E38f;
        if (f9 == -3.4028235E38f) {
            int i8 = this.f44185d;
            f9 = i8 != 4 ? i8 != 5 ? 0.5f : 1.0f : 0.0f;
        }
        int i9 = this.f44190i;
        if (i9 == Integer.MIN_VALUE) {
            int i10 = this.f44185d;
            if (i10 != 1) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        if (i10 != 5) {
                            i9 = 1;
                        }
                    }
                }
                i9 = 2;
            }
            i9 = 0;
        }
        C5213a c5213a = new C5213a();
        int i11 = this.f44185d;
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 4) {
                        if (i11 != 5) {
                            AbstractC4069E1.m7235u("Unknown textAlignment: ", i11, "WebvttCueParser");
                            alignment = null;
                        }
                    }
                }
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            } else {
                alignment = Layout.Alignment.ALIGN_CENTER;
            }
            c5213a.f20965c = alignment;
            f8 = this.f44186e;
            int i12 = this.f44187f;
            if (f8 != -3.4028235E38f || i12 != 0 || (f8 >= 0.0f && f8 <= 1.0f)) {
                if (f8 == -3.4028235E38f) {
                    f10 = f8;
                }
                c5213a.f20967e = f10;
                c5213a.f20968f = i12;
                c5213a.f20969g = this.f44188g;
                c5213a.f20970h = f9;
                c5213a.f20971i = i9;
                float f11 = this.f44191j;
                if (i9 == 0) {
                    f9 = 1.0f - f9;
                } else if (i9 == 1) {
                    f9 = f9 <= 0.5f ? f9 * 2.0f : (1.0f - f9) * 2.0f;
                } else if (i9 != 2) {
                    throw new IllegalStateException(String.valueOf(i9));
                }
                c5213a.f20974l = Math.min(f11, f9);
                c5213a.f20978p = this.f44192k;
                charSequence = this.f44184c;
                if (charSequence != null) {
                    c5213a.f20963a = charSequence;
                    c5213a.f20964b = null;
                }
                return c5213a;
            }
            f10 = 1.0f;
            c5213a.f20967e = f10;
            c5213a.f20968f = i12;
            c5213a.f20969g = this.f44188g;
            c5213a.f20970h = f9;
            c5213a.f20971i = i9;
            float f112 = this.f44191j;
            if (i9 == 0) {
            }
            c5213a.f20974l = Math.min(f112, f9);
            c5213a.f20978p = this.f44192k;
            charSequence = this.f44184c;
            if (charSequence != null) {
            }
            return c5213a;
        }
        alignment = Layout.Alignment.ALIGN_NORMAL;
        c5213a.f20965c = alignment;
        f8 = this.f44186e;
        int i122 = this.f44187f;
        if (f8 != -3.4028235E38f) {
        }
        if (f8 == -3.4028235E38f) {
        }
        c5213a.f20967e = f10;
        c5213a.f20968f = i122;
        c5213a.f20969g = this.f44188g;
        c5213a.f20970h = f9;
        c5213a.f20971i = i9;
        float f1122 = this.f44191j;
        if (i9 == 0) {
        }
        c5213a.f20974l = Math.min(f1122, f9);
        c5213a.f20978p = this.f44192k;
        charSequence = this.f44184c;
        if (charSequence != null) {
        }
        return c5213a;
    }
}
