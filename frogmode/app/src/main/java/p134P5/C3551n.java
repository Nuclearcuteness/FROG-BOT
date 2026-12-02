package p134P5;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import p023C5.C0463a;
import p085J7.AbstractC1957d;
import p142Q5.AbstractC3703a;

/* renamed from: P5.n */
/* loaded from: classes3.dex */
public final class C3551n extends AbstractC3703a {
    public static final Parcelable.Creator<C3551n> CREATOR = new C0463a(26);

    /* renamed from: m */
    public final int f12896m;

    /* renamed from: n */
    public final Account f12897n;

    /* renamed from: o */
    public final int f12898o;

    /* renamed from: p */
    public final GoogleSignInAccount f12899p;

    public C3551n(int i8, Account account, int i9, GoogleSignInAccount googleSignInAccount) {
        this.f12896m = i8;
        this.f12897n = account;
        this.f12898o = i9;
        this.f12899p = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4065Z(parcel, 1, 4);
        parcel.writeInt(this.f12896m);
        AbstractC1957d.m4057R(parcel, 2, this.f12897n, i8);
        AbstractC1957d.m4065Z(parcel, 3, 4);
        parcel.writeInt(this.f12898o);
        AbstractC1957d.m4057R(parcel, 4, this.f12899p, i8);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }
}
