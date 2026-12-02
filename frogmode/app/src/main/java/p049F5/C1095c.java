package p049F5;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import p023C5.C0463a;
import p040E5.C0881i;
import p058G5.C1298a;
import p058G5.C1303f;
import p085J7.AbstractC1957d;
import p142Q5.AbstractC3703a;
import p194W5.AbstractC5427e;

/* renamed from: F5.c */
/* loaded from: classes3.dex */
public final class C1095c extends AbstractC3703a {
    public static final Parcelable.Creator<C1095c> CREATOR;

    /* renamed from: E */
    public static final C1298a f3871E;

    /* renamed from: A */
    public final C1088D f3872A;

    /* renamed from: B */
    public C1089E f3873B;

    /* renamed from: m */
    public final String f3874m;

    /* renamed from: n */
    public final ArrayList f3875n;

    /* renamed from: o */
    public final boolean f3876o;

    /* renamed from: p */
    public final C0881i f3877p;

    /* renamed from: q */
    public final boolean f3878q;

    /* renamed from: r */
    public final C1298a f3879r;

    /* renamed from: s */
    public final boolean f3880s;

    /* renamed from: t */
    public final double f3881t;

    /* renamed from: u */
    public final boolean f3882u;

    /* renamed from: v */
    public final boolean f3883v;

    /* renamed from: w */
    public final boolean f3884w;

    /* renamed from: x */
    public final ArrayList f3885x;

    /* renamed from: y */
    public final boolean f3886y;

    /* renamed from: z */
    public final boolean f3887z;

    /* renamed from: C */
    public static final C1088D f3869C = new C1088D(false);

    /* renamed from: D */
    public static final C1089E f3870D = new C1089E(0);

    static {
        new C1303f(C1303f.f4470U, C1303f.f4471V, 10000L, null, AbstractC5427e.m8915a0("smallIconDrawableResId"), AbstractC5427e.m8915a0("stopLiveStreamDrawableResId"), AbstractC5427e.m8915a0("pauseDrawableResId"), AbstractC5427e.m8915a0("playDrawableResId"), AbstractC5427e.m8915a0("skipNextDrawableResId"), AbstractC5427e.m8915a0("skipPrevDrawableResId"), AbstractC5427e.m8915a0("forwardDrawableResId"), AbstractC5427e.m8915a0("forward10DrawableResId"), AbstractC5427e.m8915a0("forward30DrawableResId"), AbstractC5427e.m8915a0("rewindDrawableResId"), AbstractC5427e.m8915a0("rewind10DrawableResId"), AbstractC5427e.m8915a0("rewind30DrawableResId"), AbstractC5427e.m8915a0("disconnectDrawableResId"), AbstractC5427e.m8915a0("notificationImageSizeDimenResId"), AbstractC5427e.m8915a0("castingToDeviceStringResId"), AbstractC5427e.m8915a0("stopLiveStreamStringResId"), AbstractC5427e.m8915a0("pauseStringResId"), AbstractC5427e.m8915a0("playStringResId"), AbstractC5427e.m8915a0("skipNextStringResId"), AbstractC5427e.m8915a0("skipPrevStringResId"), AbstractC5427e.m8915a0("forwardStringResId"), AbstractC5427e.m8915a0("forward10StringResId"), AbstractC5427e.m8915a0("forward30StringResId"), AbstractC5427e.m8915a0("rewindStringResId"), AbstractC5427e.m8915a0("rewind10StringResId"), AbstractC5427e.m8915a0("rewind30StringResId"), AbstractC5427e.m8915a0("disconnectStringResId"), null, false, false);
        f3871E = new C1298a("com.google.android.gms.cast.framework.media.MediaIntentReceiver", null, null, null, false, false);
        CREATOR = new C0463a(6);
    }

    public C1095c(String str, ArrayList arrayList, boolean z8, C0881i c0881i, boolean z9, C1298a c1298a, boolean z10, double d8, boolean z11, boolean z12, boolean z13, ArrayList arrayList2, boolean z14, boolean z15, C1088D c1088d, C1089E c1089e) {
        this.f3874m = true == TextUtils.isEmpty(str) ? "" : str;
        int size = arrayList == null ? 0 : arrayList.size();
        ArrayList arrayList3 = new ArrayList(size);
        this.f3875n = arrayList3;
        if (size > 0) {
            arrayList3.addAll(arrayList);
        }
        this.f3876o = z8;
        this.f3877p = c0881i == null ? new C0881i() : c0881i;
        this.f3878q = z9;
        this.f3879r = c1298a;
        this.f3880s = z10;
        this.f3881t = d8;
        this.f3882u = z11;
        this.f3883v = z12;
        this.f3884w = z13;
        this.f3885x = arrayList2;
        this.f3886y = z14;
        this.f3887z = z15;
        this.f3872A = c1088d;
        this.f3873B = c1089e;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4058S(parcel, 2, this.f3874m);
        AbstractC1957d.m4059T(parcel, 3, Collections.unmodifiableList(this.f3875n));
        AbstractC1957d.m4065Z(parcel, 4, 4);
        parcel.writeInt(this.f3876o ? 1 : 0);
        AbstractC1957d.m4057R(parcel, 5, this.f3877p, i8);
        AbstractC1957d.m4065Z(parcel, 6, 4);
        parcel.writeInt(this.f3878q ? 1 : 0);
        AbstractC1957d.m4057R(parcel, 7, this.f3879r, i8);
        AbstractC1957d.m4065Z(parcel, 8, 4);
        parcel.writeInt(this.f3880s ? 1 : 0);
        AbstractC1957d.m4065Z(parcel, 9, 8);
        parcel.writeDouble(this.f3881t);
        AbstractC1957d.m4065Z(parcel, 10, 4);
        parcel.writeInt(this.f3882u ? 1 : 0);
        AbstractC1957d.m4065Z(parcel, 11, 4);
        parcel.writeInt(this.f3883v ? 1 : 0);
        AbstractC1957d.m4065Z(parcel, 12, 4);
        parcel.writeInt(this.f3884w ? 1 : 0);
        AbstractC1957d.m4059T(parcel, 13, Collections.unmodifiableList(this.f3885x));
        AbstractC1957d.m4065Z(parcel, 14, 4);
        parcel.writeInt(this.f3886y ? 1 : 0);
        AbstractC1957d.m4065Z(parcel, 15, 4);
        parcel.writeInt(0);
        AbstractC1957d.m4065Z(parcel, 16, 4);
        parcel.writeInt(this.f3887z ? 1 : 0);
        AbstractC1957d.m4057R(parcel, 17, this.f3872A, i8);
        AbstractC1957d.m4057R(parcel, 18, this.f3873B, i8);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }
}
