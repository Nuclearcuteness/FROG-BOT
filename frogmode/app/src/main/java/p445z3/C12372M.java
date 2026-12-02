package p445z3;

import android.os.Bundle;
import android.os.Parcelable;
import java.io.Serializable;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;

/* renamed from: z3.M */
/* loaded from: classes3.dex */
public final class C12372M extends AbstractC12375P {

    /* renamed from: l */
    public final Class f52249l;

    public C12372M(Class cls) {
        super(true);
        if (Parcelable.class.isAssignableFrom(cls) || Serializable.class.isAssignableFrom(cls)) {
            this.f52249l = cls;
            return;
        }
        throw new IllegalArgumentException((cls + " does not implement Parcelable or Serializable.").toString());
    }

    @Override // p445z3.AbstractC12375P
    /* renamed from: a */
    public final Object mo19608a(String str, Bundle bundle) {
        return AbstractC10303E.m16466t(bundle, "bundle", str, "key", str);
    }

    @Override // p445z3.AbstractC12375P
    /* renamed from: b */
    public final String mo19609b() {
        return this.f52249l.getName();
    }

    @Override // p445z3.AbstractC12375P
    /* renamed from: d */
    public final Object mo19611d(String str) {
        throw new UnsupportedOperationException("Parcelables don't support default values.");
    }

    @Override // p445z3.AbstractC12375P
    /* renamed from: e */
    public final void mo19612e(Bundle bundle, String str, Object obj) {
        AbstractC5444k.m9028h(str, "key");
        this.f52249l.cast(obj);
        if (obj == null || (obj instanceof Parcelable)) {
            bundle.putParcelable(str, (Parcelable) obj);
        } else if (obj instanceof Serializable) {
            bundle.putSerializable(str, (Serializable) obj);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C12372M.class.equals(obj.getClass())) {
            return false;
        }
        return AbstractC5444k.m9023c(this.f52249l, ((C12372M) obj).f52249l);
    }

    public final int hashCode() {
        return this.f52249l.hashCode();
    }
}
