package p101L5;

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import p134P5.InterfaceC3554q;
import p185V5.BinderC5038b;
import p229a6.AbstractBinderC6024a;
import p229a6.AbstractC6025b;

/* renamed from: L5.m */
/* loaded from: classes3.dex */
public abstract class AbstractBinderC2971m extends AbstractBinderC6024a implements InterfaceC3554q {

    /* renamed from: f */
    public final int f10718f;

    public AbstractBinderC2971m(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData", 0);
        if (bArr.length != 25) {
            throw new IllegalArgumentException();
        }
        this.f10718f = Arrays.hashCode(bArr);
    }

    /* renamed from: Q1 */
    public static byte[] m5263Q1(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e3) {
            throw new AssertionError(e3);
        }
    }

    @Override // p229a6.AbstractBinderC6024a
    /* renamed from: P1 */
    public final boolean mo2177P1(int i8, Parcel parcel, Parcel parcel2) {
        if (i8 == 1) {
            BinderC5038b binderC5038b = new BinderC5038b(mo5262R1());
            parcel2.writeNoException();
            AbstractC6025b.m9887c(parcel2, binderC5038b);
            return true;
        }
        if (i8 != 2) {
            return false;
        }
        parcel2.writeNoException();
        parcel2.writeInt(this.f10718f);
        return true;
    }

    /* renamed from: R1 */
    public abstract byte[] mo5262R1();

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof InterfaceC3554q)) {
            try {
                InterfaceC3554q interfaceC3554q = (InterfaceC3554q) obj;
                if (((AbstractBinderC2971m) interfaceC3554q).f10718f == this.f10718f) {
                    return Arrays.equals(mo5262R1(), (byte[]) BinderC5038b.m8219R1(new BinderC5038b(((AbstractBinderC2971m) interfaceC3554q).mo5262R1())));
                }
            } catch (RemoteException e3) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e3);
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f10718f;
    }
}
