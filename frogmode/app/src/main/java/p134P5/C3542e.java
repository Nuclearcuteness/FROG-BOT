package p134P5;

import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import p101L5.C2961c;
import p142Q5.AbstractC3703a;
import p229a6.AbstractC6025b;

/* renamed from: P5.e */
/* loaded from: classes3.dex */
public final class C3542e extends AbstractC3703a {

    /* renamed from: m */
    public final int f12857m;

    /* renamed from: n */
    public final int f12858n;

    /* renamed from: o */
    public final int f12859o;

    /* renamed from: p */
    public String f12860p;

    /* renamed from: q */
    public IBinder f12861q;

    /* renamed from: r */
    public Scope[] f12862r;

    /* renamed from: s */
    public Bundle f12863s;

    /* renamed from: t */
    public Account f12864t;

    /* renamed from: u */
    public C2961c[] f12865u;

    /* renamed from: v */
    public C2961c[] f12866v;

    /* renamed from: w */
    public final boolean f12867w;

    /* renamed from: x */
    public final int f12868x;

    /* renamed from: y */
    public boolean f12869y;

    /* renamed from: z */
    public final String f12870z;
    public static final Parcelable.Creator<C3542e> CREATOR = new C3563z(2);

    /* renamed from: A */
    public static final Scope[] f12855A = new Scope[0];

    /* renamed from: B */
    public static final C2961c[] f12856B = new C2961c[0];

    public C3542e(int i8, int i9, int i10, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, C2961c[] c2961cArr, C2961c[] c2961cArr2, boolean z8, int i11, boolean z9, String str2) {
        Scope[] scopeArr2 = scopeArr == null ? f12855A : scopeArr;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        C2961c[] c2961cArr3 = f12856B;
        C2961c[] c2961cArr4 = c2961cArr == null ? c2961cArr3 : c2961cArr;
        c2961cArr3 = c2961cArr2 != null ? c2961cArr2 : c2961cArr3;
        this.f12857m = i8;
        this.f12858n = i9;
        this.f12859o = i10;
        if ("com.google.android.gms".equals(str)) {
            this.f12860p = "com.google.android.gms";
        } else {
            this.f12860p = str;
        }
        if (i8 < 2) {
            Account account2 = null;
            if (iBinder != null) {
                int i12 = AbstractBinderC3538a.f12842f;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                IInterface c3537e = queryLocalInterface instanceof InterfaceC3543f ? (InterfaceC3543f) queryLocalInterface : new C3537E(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 1);
                if (c3537e != null) {
                    long clearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        try {
                            C3537E c3537e2 = (C3537E) c3537e;
                            Parcel m9629W = c3537e2.m9629W(c3537e2.m9630k0(), 2);
                            Account account3 = (Account) AbstractC6025b.m9885a(m9629W, Account.CREATOR);
                            m9629W.recycle();
                            Binder.restoreCallingIdentity(clearCallingIdentity);
                            account2 = account3;
                        } catch (RemoteException unused) {
                            Log.w("AccountAccessor", "Remote account accessor probably died");
                            Binder.restoreCallingIdentity(clearCallingIdentity);
                        }
                    } catch (Throwable th) {
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                        throw th;
                    }
                }
            }
            this.f12864t = account2;
        } else {
            this.f12861q = iBinder;
            this.f12864t = account;
        }
        this.f12862r = scopeArr2;
        this.f12863s = bundle2;
        this.f12865u = c2961cArr4;
        this.f12866v = c2961cArr3;
        this.f12867w = z8;
        this.f12868x = i11;
        this.f12869y = z9;
        this.f12870z = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        C3563z.m6548a(this, parcel, i8);
    }
}
