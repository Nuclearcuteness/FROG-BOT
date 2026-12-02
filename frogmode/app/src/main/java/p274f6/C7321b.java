package p274f6;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import p085J7.AbstractC1957d;
import p110M5.InterfaceC3092k;
import p134P5.C3563z;
import p142Q5.AbstractC3703a;

/* renamed from: f6.b */
/* loaded from: classes3.dex */
public final class C7321b extends AbstractC3703a implements InterfaceC3092k {
    public static final Parcelable.Creator<C7321b> CREATOR = new C3563z(9);

    /* renamed from: m */
    public final int f30081m;

    /* renamed from: n */
    public final int f30082n;

    /* renamed from: o */
    public final Intent f30083o;

    public C7321b(int i8, int i9, Intent intent) {
        this.f30081m = i8;
        this.f30082n = i9;
        this.f30083o = intent;
    }

    @Override // p110M5.InterfaceC3092k
    /* renamed from: a */
    public final Status mo2778a() {
        return this.f30082n == 0 ? Status.f26694q : Status.f26696s;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4065Z(parcel, 1, 4);
        parcel.writeInt(this.f30081m);
        AbstractC1957d.m4065Z(parcel, 2, 4);
        parcel.writeInt(this.f30082n);
        AbstractC1957d.m4057R(parcel, 3, this.f30083o, i8);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }
}
