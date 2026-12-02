package p058G5;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.cast.framework.media.MediaIntentReceiver;
import com.google.android.gms.internal.cast.AbstractC6609K;
import com.google.android.gms.internal.cast.C6601I;
import com.google.android.gms.internal.cast.C6629P;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p023C5.C0463a;
import p085J7.AbstractC1957d;
import p142Q5.AbstractC3703a;
import p349o.AbstractC10303E;

/* renamed from: G5.f */
/* loaded from: classes3.dex */
public final class C1303f extends AbstractC3703a {
    public static final Parcelable.Creator<C1303f> CREATOR;

    /* renamed from: U */
    public static final C6629P f4470U;

    /* renamed from: V */
    public static final int[] f4471V;

    /* renamed from: A */
    public final int f4472A;

    /* renamed from: B */
    public final int f4473B;

    /* renamed from: C */
    public final int f4474C;

    /* renamed from: D */
    public final int f4475D;

    /* renamed from: E */
    public final int f4476E;

    /* renamed from: F */
    public final int f4477F;

    /* renamed from: G */
    public final int f4478G;

    /* renamed from: H */
    public final int f4479H;

    /* renamed from: I */
    public final int f4480I;

    /* renamed from: J */
    public final int f4481J;

    /* renamed from: K */
    public final int f4482K;

    /* renamed from: L */
    public final int f4483L;

    /* renamed from: M */
    public final int f4484M;

    /* renamed from: N */
    public final int f4485N;

    /* renamed from: O */
    public final int f4486O;

    /* renamed from: P */
    public final int f4487P;

    /* renamed from: Q */
    public final int f4488Q;

    /* renamed from: R */
    public final C1320w f4489R;

    /* renamed from: S */
    public final boolean f4490S;

    /* renamed from: T */
    public final boolean f4491T;

    /* renamed from: m */
    public final ArrayList f4492m;

    /* renamed from: n */
    public final int[] f4493n;

    /* renamed from: o */
    public final long f4494o;

    /* renamed from: p */
    public final String f4495p;

    /* renamed from: q */
    public final int f4496q;

    /* renamed from: r */
    public final int f4497r;

    /* renamed from: s */
    public final int f4498s;

    /* renamed from: t */
    public final int f4499t;

    /* renamed from: u */
    public final int f4500u;

    /* renamed from: v */
    public final int f4501v;

    /* renamed from: w */
    public final int f4502w;

    /* renamed from: x */
    public final int f4503x;

    /* renamed from: y */
    public final int f4504y;

    /* renamed from: z */
    public final int f4505z;

    static {
        C6601I c6601i = AbstractC6609K.f26841n;
        Object[] objArr = {MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK, MediaIntentReceiver.ACTION_STOP_CASTING};
        for (int i8 = 0; i8 < 2; i8++) {
            if (objArr[i8] == null) {
                throw new NullPointerException(AbstractC10303E.m16467u(i8, "at index "));
            }
        }
        f4470U = AbstractC6609K.m11824l(2, objArr);
        f4471V = new int[]{0, 1};
        CREATOR = new C0463a(8);
    }

    public C1303f(List list, int[] iArr, long j8, String str, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24, int i25, int i26, int i27, int i28, int i29, int i30, int i31, int i32, int i33, int i34, IBinder iBinder, boolean z8, boolean z9) {
        C1320w c1320w;
        this.f4492m = new ArrayList(list);
        this.f4493n = Arrays.copyOf(iArr, iArr.length);
        this.f4494o = j8;
        this.f4495p = str;
        this.f4496q = i8;
        this.f4497r = i9;
        this.f4498s = i10;
        this.f4499t = i11;
        this.f4500u = i12;
        this.f4501v = i13;
        this.f4502w = i14;
        this.f4503x = i15;
        this.f4504y = i16;
        this.f4505z = i17;
        this.f4472A = i18;
        this.f4473B = i19;
        this.f4474C = i20;
        this.f4475D = i21;
        this.f4476E = i22;
        this.f4477F = i23;
        this.f4478G = i24;
        this.f4479H = i25;
        this.f4480I = i26;
        this.f4481J = i27;
        this.f4482K = i28;
        this.f4483L = i29;
        this.f4484M = i30;
        this.f4485N = i31;
        this.f4486O = i32;
        this.f4487P = i33;
        this.f4488Q = i34;
        this.f4490S = z8;
        this.f4491T = z9;
        if (iBinder == null) {
            c1320w = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.INotificationActionsProvider");
            c1320w = queryLocalInterface instanceof C1320w ? (C1320w) queryLocalInterface : new C1320w(iBinder, "com.google.android.gms.cast.framework.media.INotificationActionsProvider", 2);
        }
        this.f4489R = c1320w;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4059T(parcel, 2, this.f4492m);
        int[] iArr = this.f4493n;
        AbstractC1957d.m4055P(parcel, 3, Arrays.copyOf(iArr, iArr.length));
        AbstractC1957d.m4065Z(parcel, 4, 8);
        parcel.writeLong(this.f4494o);
        AbstractC1957d.m4058S(parcel, 5, this.f4495p);
        AbstractC1957d.m4065Z(parcel, 6, 4);
        parcel.writeInt(this.f4496q);
        AbstractC1957d.m4065Z(parcel, 7, 4);
        parcel.writeInt(this.f4497r);
        AbstractC1957d.m4065Z(parcel, 8, 4);
        parcel.writeInt(this.f4498s);
        AbstractC1957d.m4065Z(parcel, 9, 4);
        parcel.writeInt(this.f4499t);
        AbstractC1957d.m4065Z(parcel, 10, 4);
        parcel.writeInt(this.f4500u);
        AbstractC1957d.m4065Z(parcel, 11, 4);
        parcel.writeInt(this.f4501v);
        AbstractC1957d.m4065Z(parcel, 12, 4);
        parcel.writeInt(this.f4502w);
        AbstractC1957d.m4065Z(parcel, 13, 4);
        parcel.writeInt(this.f4503x);
        AbstractC1957d.m4065Z(parcel, 14, 4);
        parcel.writeInt(this.f4504y);
        AbstractC1957d.m4065Z(parcel, 15, 4);
        parcel.writeInt(this.f4505z);
        AbstractC1957d.m4065Z(parcel, 16, 4);
        parcel.writeInt(this.f4472A);
        AbstractC1957d.m4065Z(parcel, 17, 4);
        parcel.writeInt(this.f4473B);
        AbstractC1957d.m4065Z(parcel, 18, 4);
        parcel.writeInt(this.f4474C);
        AbstractC1957d.m4065Z(parcel, 19, 4);
        parcel.writeInt(this.f4475D);
        AbstractC1957d.m4065Z(parcel, 20, 4);
        parcel.writeInt(this.f4476E);
        AbstractC1957d.m4065Z(parcel, 21, 4);
        parcel.writeInt(this.f4477F);
        AbstractC1957d.m4065Z(parcel, 22, 4);
        parcel.writeInt(this.f4478G);
        AbstractC1957d.m4065Z(parcel, 23, 4);
        parcel.writeInt(this.f4479H);
        AbstractC1957d.m4065Z(parcel, 24, 4);
        parcel.writeInt(this.f4480I);
        AbstractC1957d.m4065Z(parcel, 25, 4);
        parcel.writeInt(this.f4481J);
        AbstractC1957d.m4065Z(parcel, 26, 4);
        parcel.writeInt(this.f4482K);
        AbstractC1957d.m4065Z(parcel, 27, 4);
        parcel.writeInt(this.f4483L);
        AbstractC1957d.m4065Z(parcel, 28, 4);
        parcel.writeInt(this.f4484M);
        AbstractC1957d.m4065Z(parcel, 29, 4);
        parcel.writeInt(this.f4485N);
        AbstractC1957d.m4065Z(parcel, 30, 4);
        parcel.writeInt(this.f4486O);
        AbstractC1957d.m4065Z(parcel, 31, 4);
        parcel.writeInt(this.f4487P);
        AbstractC1957d.m4065Z(parcel, 32, 4);
        parcel.writeInt(this.f4488Q);
        C1320w c1320w = this.f4489R;
        AbstractC1957d.m4054O(parcel, 33, c1320w == null ? null : c1320w.f23054f);
        AbstractC1957d.m4065Z(parcel, 34, 4);
        parcel.writeInt(this.f4490S ? 1 : 0);
        AbstractC1957d.m4065Z(parcel, 35, 4);
        parcel.writeInt(this.f4491T ? 1 : 0);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }
}
