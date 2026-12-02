package p445z3;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.lifecycle.EnumC6223p;
import p134P5.C3563z;
import p195W6.AbstractC5444k;

/* renamed from: z3.n */
/* loaded from: classes.dex */
public final class C12392n implements Parcelable {
    public static final Parcelable.Creator<C12392n> CREATOR = new C3563z(29);

    /* renamed from: m */
    public final String f52301m;

    /* renamed from: n */
    public final int f52302n;

    /* renamed from: o */
    public final Bundle f52303o;

    /* renamed from: p */
    public final Bundle f52304p;

    public C12392n(C12391m c12391m) {
        AbstractC5444k.m9028h(c12391m, "entry");
        this.f52301m = c12391m.f52294r;
        this.f52302n = c12391m.f52290n.f52360r;
        this.f52303o = c12391m.m19630c();
        Bundle bundle = new Bundle();
        this.f52304p = bundle;
        c12391m.f52297u.m646g(bundle);
    }

    /* renamed from: a */
    public final C12391m m19633a(Context context, AbstractC12403y abstractC12403y, EnumC6223p enumC6223p, C12397s c12397s) {
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(enumC6223p, "hostLifecycleState");
        Bundle bundle = this.f52303o;
        if (bundle != null) {
            bundle.setClassLoader(context.getClassLoader());
        } else {
            bundle = null;
        }
        Bundle bundle2 = bundle;
        String str = this.f52301m;
        AbstractC5444k.m9028h(str, "id");
        return new C12391m(context, abstractC12403y, bundle2, enumC6223p, c12397s, str, this.f52304p);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        AbstractC5444k.m9028h(parcel, "parcel");
        parcel.writeString(this.f52301m);
        parcel.writeInt(this.f52302n);
        parcel.writeBundle(this.f52303o);
        parcel.writeBundle(this.f52304p);
    }

    public C12392n(Parcel parcel) {
        String readString = parcel.readString();
        AbstractC5444k.m9025e(readString);
        this.f52301m = readString;
        this.f52302n = parcel.readInt();
        this.f52303o = parcel.readBundle(C12392n.class.getClassLoader());
        Bundle readBundle = parcel.readBundle(C12392n.class.getClassLoader());
        AbstractC5444k.m9025e(readBundle);
        this.f52304p = readBundle;
    }
}
