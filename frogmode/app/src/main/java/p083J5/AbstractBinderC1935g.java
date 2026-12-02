package p083J5;

import android.os.Parcel;
import com.google.android.gms.internal.cast.AbstractC6753u;
import org.chromium.net.UrlRequest;
import p040E5.C0876d;
import p229a6.AbstractBinderC6024a;
import p442z0.AbstractC12295c;

/* renamed from: J5.g */
/* loaded from: classes3.dex */
public abstract class AbstractBinderC1935g extends AbstractBinderC6024a implements InterfaceC1936h {
    public AbstractBinderC1935g() {
        super("com.google.android.gms.cast.internal.ICastDeviceControllerListener", 1);
    }

    @Override // p229a6.AbstractBinderC6024a
    /* renamed from: P1 */
    public final boolean mo2177P1(int i8, Parcel parcel, Parcel parcel2) {
        switch (i8) {
            case 1:
                int readInt = parcel.readInt();
                AbstractC6753u.m12045b(parcel);
                mo1943d1(readInt);
                return true;
            case 2:
                C0876d c0876d = (C0876d) AbstractC6753u.m12044a(parcel, C0876d.CREATOR);
                String readString = parcel.readString();
                String readString2 = parcel.readString();
                boolean z8 = parcel.readInt() != 0;
                AbstractC6753u.m12045b(parcel);
                mo1949t(c0876d, readString, readString2, z8);
                return true;
            case 3:
                int readInt2 = parcel.readInt();
                AbstractC6753u.m12045b(parcel);
                mo1951v1(readInt2);
                return true;
            case 4:
                parcel.readString();
                parcel.readDouble();
                int i9 = AbstractC6753u.f27176a;
                parcel.readInt();
                AbstractC6753u.m12045b(parcel);
                mo1946k1();
                return true;
            case 5:
                String readString3 = parcel.readString();
                String readString4 = parcel.readString();
                AbstractC6753u.m12045b(parcel);
                mo1945j1(readString3, readString4);
                return true;
            case 6:
                String readString5 = parcel.readString();
                byte[] createByteArray = parcel.createByteArray();
                AbstractC6753u.m12045b(parcel);
                mo1938A1(readString5, createByteArray);
                return true;
            case 7:
                int readInt3 = parcel.readInt();
                AbstractC6753u.m12045b(parcel);
                mo1944g(readInt3);
                return true;
            case 8:
                int readInt4 = parcel.readInt();
                AbstractC6753u.m12045b(parcel);
                mo1948r(readInt4);
                return true;
            case 9:
                int readInt5 = parcel.readInt();
                AbstractC6753u.m12045b(parcel);
                mo1952y(readInt5);
                return true;
            case 10:
                parcel.readString();
                long readLong = parcel.readLong();
                int readInt6 = parcel.readInt();
                AbstractC6753u.m12045b(parcel);
                mo1950u1(readInt6, readLong);
                return true;
            case 11:
                parcel.readString();
                long readLong2 = parcel.readLong();
                AbstractC6753u.m12045b(parcel);
                mo1939E1(readLong2);
                return true;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C1931c c1931c = (C1931c) AbstractC6753u.m12044a(parcel, C1931c.CREATOR);
                AbstractC6753u.m12045b(parcel);
                mo1947m0(c1931c);
                return true;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C1932d c1932d = (C1932d) AbstractC6753u.m12044a(parcel, C1932d.CREATOR);
                AbstractC6753u.m12045b(parcel);
                mo1940F0(c1932d);
                return true;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                int readInt7 = parcel.readInt();
                AbstractC6753u.m12045b(parcel);
                mo1941N(readInt7);
                return true;
            case AbstractC12295c.f51960e /* 15 */:
                int readInt8 = parcel.readInt();
                AbstractC6753u.m12045b(parcel);
                mo1942V0(readInt8);
                return true;
            default:
                return false;
        }
    }
}
