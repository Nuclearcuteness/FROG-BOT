package p309j3;

import android.graphics.Color;
import p129P.AbstractC3489c;
import p159S4.AbstractC4069E1;
import p199X1.AbstractC5622e;
import p241b7.AbstractC6437i;

/* renamed from: j3.d */
/* loaded from: classes3.dex */
public final class C8930d {

    /* renamed from: a */
    public final String f37413a;

    /* renamed from: b */
    public final int f37414b;

    /* renamed from: c */
    public final Integer f37415c;

    /* renamed from: d */
    public final Integer f37416d;

    /* renamed from: e */
    public final float f37417e;

    /* renamed from: f */
    public final boolean f37418f;

    /* renamed from: g */
    public final boolean f37419g;

    /* renamed from: h */
    public final boolean f37420h;

    /* renamed from: i */
    public final boolean f37421i;

    /* renamed from: j */
    public final int f37422j;

    public C8930d(String str, int i8, Integer num, Integer num2, float f8, boolean z8, boolean z9, boolean z10, boolean z11, int i9) {
        this.f37413a = str;
        this.f37414b = i8;
        this.f37415c = num;
        this.f37416d = num2;
        this.f37417e = f8;
        this.f37418f = z8;
        this.f37419g = z9;
        this.f37420h = z10;
        this.f37421i = z11;
        this.f37422j = i9;
    }

    /* renamed from: a */
    public static int m14887a(String str) {
        boolean z8;
        try {
            int parseInt = Integer.parseInt(str.trim());
            switch (parseInt) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                    z8 = true;
                    break;
                default:
                    z8 = false;
                    break;
            }
            if (z8) {
                return parseInt;
            }
        } catch (NumberFormatException unused) {
        }
        AbstractC4069E1.m7236v("Ignoring unknown alignment: ", str, "SsaStyle");
        return -1;
    }

    /* renamed from: b */
    public static boolean m14888b(String str) {
        try {
            int parseInt = Integer.parseInt(str);
            return parseInt == 1 || parseInt == -1;
        } catch (NumberFormatException e3) {
            AbstractC5622e.m9365l("SsaStyle", "Failed to parse boolean value: '" + str + "'", e3);
            return false;
        }
    }

    /* renamed from: c */
    public static Integer m14889c(String str) {
        try {
            long parseLong = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            AbstractC3489c.m6489z(parseLong <= 4294967295L);
            return Integer.valueOf(Color.argb(AbstractC6437i.m11050z(((parseLong >> 24) & 255) ^ 255), AbstractC6437i.m11050z(parseLong & 255), AbstractC6437i.m11050z((parseLong >> 8) & 255), AbstractC6437i.m11050z((parseLong >> 16) & 255)));
        } catch (IllegalArgumentException e3) {
            AbstractC5622e.m9365l("SsaStyle", "Failed to parse color expression: '" + str + "'", e3);
            return null;
        }
    }
}
