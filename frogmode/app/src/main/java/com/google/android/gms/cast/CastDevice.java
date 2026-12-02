package com.google.android.gms.cast;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import p040E5.C0895w;
import p083J5.AbstractC1929a;
import p083J5.C1952x;
import p085J7.AbstractC1957d;
import p142Q5.AbstractC3703a;
import p188W.AbstractC5147m;

/* loaded from: classes3.dex */
public class CastDevice extends AbstractC3703a implements ReflectedParcelable {
    public static final Parcelable.Creator<CastDevice> CREATOR = new C0895w(22);

    /* renamed from: A */
    public final byte[] f26619A;

    /* renamed from: B */
    public final String f26620B;

    /* renamed from: C */
    public final boolean f26621C;

    /* renamed from: D */
    public final C1952x f26622D;

    /* renamed from: E */
    public final Integer f26623E;

    /* renamed from: m */
    public final String f26624m;

    /* renamed from: n */
    public final String f26625n;

    /* renamed from: o */
    public final InetAddress f26626o;

    /* renamed from: p */
    public final String f26627p;

    /* renamed from: q */
    public final String f26628q;

    /* renamed from: r */
    public final String f26629r;

    /* renamed from: s */
    public final int f26630s;

    /* renamed from: t */
    public final List f26631t;

    /* renamed from: u */
    public final int f26632u;

    /* renamed from: v */
    public final int f26633v;

    /* renamed from: w */
    public final String f26634w;

    /* renamed from: x */
    public final String f26635x;

    /* renamed from: y */
    public final int f26636y;

    /* renamed from: z */
    public final String f26637z;

    public CastDevice(String str, String str2, String str3, String str4, String str5, int i8, ArrayList arrayList, int i9, int i10, String str6, String str7, int i11, String str8, byte[] bArr, String str9, boolean z8, C1952x c1952x, Integer num) {
        this.f26624m = str == null ? "" : str;
        str2 = str2 == null ? "" : str2;
        this.f26625n = str2;
        if (!TextUtils.isEmpty(str2)) {
            try {
                this.f26626o = InetAddress.getByName(str2);
            } catch (UnknownHostException e3) {
                Log.i("CastDevice", "Unable to convert host address (" + this.f26625n + ") to ipaddress: " + e3.getMessage());
            }
        }
        this.f26627p = str3 == null ? "" : str3;
        this.f26628q = str4 == null ? "" : str4;
        this.f26629r = str5 == null ? "" : str5;
        this.f26630s = i8;
        this.f26631t = arrayList == null ? new ArrayList() : arrayList;
        this.f26632u = i9;
        this.f26633v = i10;
        this.f26634w = str6 == null ? "" : str6;
        this.f26635x = str7;
        this.f26636y = i11;
        this.f26637z = str8;
        this.f26619A = bArr;
        this.f26620B = str9;
        this.f26621C = z8;
        this.f26622D = c1952x;
        this.f26623E = num;
    }

    /* renamed from: b */
    public static CastDevice m11601b(Bundle bundle) {
        ClassLoader classLoader;
        if (bundle == null || (classLoader = CastDevice.class.getClassLoader()) == null) {
            return null;
        }
        bundle.setClassLoader(classLoader);
        return (CastDevice) bundle.getParcelable("com.google.android.gms.cast.EXTRA_CAST_DEVICE");
    }

    /* renamed from: c */
    public final boolean m11602c(int i8) {
        return (this.f26632u & i8) == i8;
    }

    /* renamed from: d */
    public final C1952x m11603d() {
        C1952x c1952x = this.f26622D;
        if (c1952x == null) {
            return (m11602c(32) || m11602c(64)) ? new C1952x(1, false, false) : c1952x;
        }
        return c1952x;
    }

    public final boolean equals(Object obj) {
        int i8;
        int i9;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CastDevice)) {
            return false;
        }
        CastDevice castDevice = (CastDevice) obj;
        String str = this.f26624m;
        if (str == null) {
            return castDevice.f26624m == null;
        }
        if (AbstractC1929a.m3974e(str, castDevice.f26624m) && AbstractC1929a.m3974e(this.f26626o, castDevice.f26626o) && AbstractC1929a.m3974e(this.f26628q, castDevice.f26628q) && AbstractC1929a.m3974e(this.f26627p, castDevice.f26627p)) {
            String str2 = this.f26629r;
            String str3 = castDevice.f26629r;
            if (AbstractC1929a.m3974e(str2, str3) && (i8 = this.f26630s) == (i9 = castDevice.f26630s) && AbstractC1929a.m3974e(this.f26631t, castDevice.f26631t) && this.f26632u == castDevice.f26632u && this.f26633v == castDevice.f26633v && AbstractC1929a.m3974e(this.f26634w, castDevice.f26634w) && AbstractC1929a.m3974e(Integer.valueOf(this.f26636y), Integer.valueOf(castDevice.f26636y)) && AbstractC1929a.m3974e(this.f26637z, castDevice.f26637z) && AbstractC1929a.m3974e(this.f26635x, castDevice.f26635x) && AbstractC1929a.m3974e(str2, str3) && i8 == i9) {
                byte[] bArr = castDevice.f26619A;
                byte[] bArr2 = this.f26619A;
                if (((bArr2 == null && bArr == null) || Arrays.equals(bArr2, bArr)) && AbstractC1929a.m3974e(this.f26620B, castDevice.f26620B) && this.f26621C == castDevice.f26621C && AbstractC1929a.m3974e(m11603d(), castDevice.m11603d())) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f26624m;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        String str = this.f26627p;
        if (!TextUtils.isEmpty(str)) {
            int length = str.length();
            str = length <= 2 ? length == 2 ? "xx" : "x" : String.format(locale, "%c%d%c", Character.valueOf(str.charAt(0)), Integer.valueOf(length - 2), Character.valueOf(str.charAt(length - 1)));
        }
        return AbstractC5147m.m8448s(AbstractC5147m.m8452w("\"", str, "\" ("), this.f26624m, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4058S(parcel, 2, this.f26624m);
        AbstractC1957d.m4058S(parcel, 3, this.f26625n);
        AbstractC1957d.m4058S(parcel, 4, this.f26627p);
        AbstractC1957d.m4058S(parcel, 5, this.f26628q);
        AbstractC1957d.m4058S(parcel, 6, this.f26629r);
        AbstractC1957d.m4065Z(parcel, 7, 4);
        parcel.writeInt(this.f26630s);
        AbstractC1957d.m4061V(parcel, 8, Collections.unmodifiableList(this.f26631t));
        AbstractC1957d.m4065Z(parcel, 9, 4);
        parcel.writeInt(this.f26632u);
        AbstractC1957d.m4065Z(parcel, 10, 4);
        parcel.writeInt(this.f26633v);
        AbstractC1957d.m4058S(parcel, 11, this.f26634w);
        AbstractC1957d.m4058S(parcel, 12, this.f26635x);
        AbstractC1957d.m4065Z(parcel, 13, 4);
        parcel.writeInt(this.f26636y);
        AbstractC1957d.m4058S(parcel, 14, this.f26637z);
        byte[] bArr = this.f26619A;
        if (bArr != null) {
            int m4063X2 = AbstractC1957d.m4063X(parcel, 15);
            parcel.writeByteArray(bArr);
            AbstractC1957d.m4064Y(parcel, m4063X2);
        }
        AbstractC1957d.m4058S(parcel, 16, this.f26620B);
        AbstractC1957d.m4065Z(parcel, 17, 4);
        parcel.writeInt(this.f26621C ? 1 : 0);
        AbstractC1957d.m4057R(parcel, 18, m11603d(), i8);
        Integer num = this.f26623E;
        if (num != null) {
            AbstractC1957d.m4065Z(parcel, 19, 4);
            parcel.writeInt(num.intValue());
        }
        AbstractC1957d.m4064Y(parcel, m4063X);
    }
}
