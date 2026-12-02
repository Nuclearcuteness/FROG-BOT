package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import java.nio.charset.Charset;
import p140Q3.AbstractC3657b;
import p140Q3.C3658c;

/* loaded from: classes3.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(AbstractC3657b abstractC3657b) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f24573a = abstractC3657b.m6825f(iconCompat.f24573a, 1);
        byte[] bArr = iconCompat.f24575c;
        if (abstractC3657b.mo6824e(2)) {
            Parcel parcel = ((C3658c) abstractC3657b).f13275e;
            int readInt = parcel.readInt();
            if (readInt < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[readInt];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.f24575c = bArr;
        iconCompat.f24576d = abstractC3657b.m6826g(iconCompat.f24576d, 3);
        iconCompat.f24577e = abstractC3657b.m6825f(iconCompat.f24577e, 4);
        iconCompat.f24578f = abstractC3657b.m6825f(iconCompat.f24578f, 5);
        iconCompat.f24579g = (ColorStateList) abstractC3657b.m6826g(iconCompat.f24579g, 6);
        String str = iconCompat.f24581i;
        if (abstractC3657b.mo6824e(7)) {
            str = ((C3658c) abstractC3657b).f13275e.readString();
        }
        iconCompat.f24581i = str;
        String str2 = iconCompat.f24582j;
        if (abstractC3657b.mo6824e(8)) {
            str2 = ((C3658c) abstractC3657b).f13275e.readString();
        }
        iconCompat.f24582j = str2;
        iconCompat.f24580h = PorterDuff.Mode.valueOf(iconCompat.f24581i);
        switch (iconCompat.f24573a) {
            case -1:
                Parcelable parcelable = iconCompat.f24576d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.f24574b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.f24576d;
                if (parcelable2 != null) {
                    iconCompat.f24574b = parcelable2;
                    return iconCompat;
                }
                byte[] bArr3 = iconCompat.f24575c;
                iconCompat.f24574b = bArr3;
                iconCompat.f24573a = 3;
                iconCompat.f24577e = 0;
                iconCompat.f24578f = bArr3.length;
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str3 = new String(iconCompat.f24575c, Charset.forName("UTF-16"));
                iconCompat.f24574b = str3;
                if (iconCompat.f24573a == 2 && iconCompat.f24582j == null) {
                    iconCompat.f24582j = str3.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.f24574b = iconCompat.f24575c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, AbstractC3657b abstractC3657b) {
        abstractC3657b.getClass();
        iconCompat.f24581i = iconCompat.f24580h.name();
        switch (iconCompat.f24573a) {
            case -1:
                iconCompat.f24576d = (Parcelable) iconCompat.f24574b;
                break;
            case 1:
            case 5:
                iconCompat.f24576d = (Parcelable) iconCompat.f24574b;
                break;
            case 2:
                iconCompat.f24575c = ((String) iconCompat.f24574b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.f24575c = (byte[]) iconCompat.f24574b;
                break;
            case 4:
            case 6:
                iconCompat.f24575c = iconCompat.f24574b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i8 = iconCompat.f24573a;
        if (-1 != i8) {
            abstractC3657b.m6829j(i8, 1);
        }
        byte[] bArr = iconCompat.f24575c;
        if (bArr != null) {
            abstractC3657b.mo6828i(2);
            int length = bArr.length;
            Parcel parcel = ((C3658c) abstractC3657b).f13275e;
            parcel.writeInt(length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.f24576d;
        if (parcelable != null) {
            abstractC3657b.m6830k(parcelable, 3);
        }
        int i9 = iconCompat.f24577e;
        if (i9 != 0) {
            abstractC3657b.m6829j(i9, 4);
        }
        int i10 = iconCompat.f24578f;
        if (i10 != 0) {
            abstractC3657b.m6829j(i10, 5);
        }
        ColorStateList colorStateList = iconCompat.f24579g;
        if (colorStateList != null) {
            abstractC3657b.m6830k(colorStateList, 6);
        }
        String str = iconCompat.f24581i;
        if (str != null) {
            abstractC3657b.mo6828i(7);
            ((C3658c) abstractC3657b).f13275e.writeString(str);
        }
        String str2 = iconCompat.f24582j;
        if (str2 != null) {
            abstractC3657b.mo6828i(8);
            ((C3658c) abstractC3657b).f13275e.writeString(str2);
        }
    }
}
