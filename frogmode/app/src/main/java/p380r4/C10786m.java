package p380r4;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.os.Build;
import java.util.Arrays;
import p195W6.AbstractC5444k;
import p389s4.C10886h;
import p389s4.EnumC10885g;
import p395t2.AbstractC10980c;
import p449z7.C12503x;

/* renamed from: r4.m */
/* loaded from: classes.dex */
public final class C10786m {

    /* renamed from: a */
    public final Context f45933a;

    /* renamed from: b */
    public final Bitmap.Config f45934b;

    /* renamed from: c */
    public final ColorSpace f45935c;

    /* renamed from: d */
    public final C10886h f45936d;

    /* renamed from: e */
    public final EnumC10885g f45937e;

    /* renamed from: f */
    public final boolean f45938f;

    /* renamed from: g */
    public final boolean f45939g;

    /* renamed from: h */
    public final boolean f45940h;

    /* renamed from: i */
    public final String f45941i;

    /* renamed from: j */
    public final C12503x f45942j;

    /* renamed from: k */
    public final C10790q f45943k;

    /* renamed from: l */
    public final C10788o f45944l;

    /* renamed from: m */
    public final EnumC10774a f45945m;

    /* renamed from: n */
    public final EnumC10774a f45946n;

    /* renamed from: o */
    public final EnumC10774a f45947o;

    public C10786m(Context context, Bitmap.Config config, ColorSpace colorSpace, C10886h c10886h, EnumC10885g enumC10885g, boolean z8, boolean z9, boolean z10, String str, C12503x c12503x, C10790q c10790q, C10788o c10788o, EnumC10774a enumC10774a, EnumC10774a enumC10774a2, EnumC10774a enumC10774a3) {
        this.f45933a = context;
        this.f45934b = config;
        this.f45935c = colorSpace;
        this.f45936d = c10886h;
        this.f45937e = enumC10885g;
        this.f45938f = z8;
        this.f45939g = z9;
        this.f45940h = z10;
        this.f45941i = str;
        this.f45942j = c12503x;
        this.f45943k = c10790q;
        this.f45944l = c10788o;
        this.f45945m = enumC10774a;
        this.f45946n = enumC10774a2;
        this.f45947o = enumC10774a3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10786m)) {
            return false;
        }
        C10786m c10786m = (C10786m) obj;
        if (AbstractC5444k.m9023c(this.f45933a, c10786m.f45933a) && this.f45934b == c10786m.f45934b) {
            return (Build.VERSION.SDK_INT < 26 || AbstractC5444k.m9023c(this.f45935c, c10786m.f45935c)) && AbstractC5444k.m9023c(this.f45936d, c10786m.f45936d) && this.f45937e == c10786m.f45937e && this.f45938f == c10786m.f45938f && this.f45939g == c10786m.f45939g && this.f45940h == c10786m.f45940h && AbstractC5444k.m9023c(this.f45941i, c10786m.f45941i) && AbstractC5444k.m9023c(this.f45942j, c10786m.f45942j) && AbstractC5444k.m9023c(this.f45943k, c10786m.f45943k) && AbstractC5444k.m9023c(this.f45944l, c10786m.f45944l) && this.f45945m == c10786m.f45945m && this.f45946n == c10786m.f45946n && this.f45947o == c10786m.f45947o;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.f45934b.hashCode() + (this.f45933a.hashCode() * 31)) * 31;
        ColorSpace colorSpace = this.f45935c;
        int m17930l = (AbstractC10980c.m17930l(this.f45940h) + ((AbstractC10980c.m17930l(this.f45939g) + ((AbstractC10980c.m17930l(this.f45938f) + ((this.f45937e.hashCode() + ((this.f45936d.hashCode() + ((hashCode + (colorSpace != null ? colorSpace.hashCode() : 0)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        String str = this.f45941i;
        return this.f45947o.hashCode() + ((this.f45946n.hashCode() + ((this.f45945m.hashCode() + ((this.f45944l.f45950m.hashCode() + ((this.f45943k.f45959a.hashCode() + ((((m17930l + (str != null ? str.hashCode() : 0)) * 31) + Arrays.hashCode(this.f45942j.f52722m)) * 31)) * 31)) * 31)) * 31)) * 31);
    }
}
