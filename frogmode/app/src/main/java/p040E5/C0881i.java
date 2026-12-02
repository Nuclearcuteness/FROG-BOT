package p040E5;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Pattern;
import p083J5.AbstractC1929a;
import p085J7.AbstractC1957d;
import p142Q5.AbstractC3703a;
import p271f3.AbstractC7166j;

/* renamed from: E5.i */
/* loaded from: classes3.dex */
public final class C0881i extends AbstractC3703a {
    public static final Parcelable.Creator<C0881i> CREATOR = new C0895w(5);

    /* renamed from: m */
    public final boolean f3143m;

    /* renamed from: n */
    public final String f3144n;

    /* renamed from: o */
    public final boolean f3145o;

    /* renamed from: p */
    public final C0880h f3146p;

    public C0881i(boolean z8, String str, boolean z9, C0880h c0880h) {
        this.f3143m = z8;
        this.f3144n = str;
        this.f3145o = z9;
        this.f3146p = c0880h;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0881i)) {
            return false;
        }
        C0881i c0881i = (C0881i) obj;
        return this.f3143m == c0881i.f3143m && AbstractC1929a.m3974e(this.f3144n, c0881i.f3144n) && this.f3145o == c0881i.f3145o && AbstractC1929a.m3974e(this.f3146p, c0881i.f3146p);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f3143m), this.f3144n, Boolean.valueOf(this.f3145o), this.f3146p});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LaunchOptions(relaunchIfRunning=");
        sb.append(this.f3143m);
        sb.append(", language=");
        sb.append(this.f3144n);
        sb.append(", androidReceiverCompatible: ");
        return AbstractC7166j.m12520n(")", sb, this.f3145o);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4065Z(parcel, 2, 4);
        parcel.writeInt(this.f3143m ? 1 : 0);
        AbstractC1957d.m4058S(parcel, 3, this.f3144n);
        AbstractC1957d.m4065Z(parcel, 4, 4);
        parcel.writeInt(this.f3145o ? 1 : 0);
        AbstractC1957d.m4057R(parcel, 5, this.f3146p, i8);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0881i() {
        this(false, r1.toString(), false, null);
        Locale locale = Locale.getDefault();
        Pattern pattern = AbstractC1929a.f6965a;
        StringBuilder sb = new StringBuilder(20);
        sb.append(locale.getLanguage());
        String country = locale.getCountry();
        if (!TextUtils.isEmpty(country)) {
            sb.append('-');
            sb.append(country);
        }
        String variant = locale.getVariant();
        if (!TextUtils.isEmpty(variant)) {
            sb.append('-');
            sb.append(variant);
        }
    }
}
