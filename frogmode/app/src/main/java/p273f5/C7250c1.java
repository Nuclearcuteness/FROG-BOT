package p273f5;

import android.content.Context;
import android.net.Uri;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p117N4.EnumC3170a;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;

/* renamed from: f5.c1 */
/* loaded from: classes3.dex */
public final class C7250c1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ Context f29480q;

    /* renamed from: r */
    public final /* synthetic */ Uri f29481r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7250c1(Context context, Uri uri, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f29480q = context;
        this.f29481r = uri;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7250c1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7250c1(this.f29480q, this.f29481r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        InputStream openInputStream = this.f29480q.getContentResolver().openInputStream(this.f29481r);
        if (openInputStream == null) {
            AbstractC3656a.m6785J(EnumC3170a.f11367E0, new Object[0], "The document picker returned a file nothing could be read from.", null, null, 12);
            throw null;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.min(8192, 16777216));
            byte[] bArr = new byte[8192];
            int i8 = 0;
            while (true) {
                int read = openInputStream.read(bArr);
                if (read < 0) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    AbstractC5444k.m9027g(byteArray, "toByteArray(...)");
                    openInputStream.close();
                    return byteArray;
                }
                i8 += read;
                if (i8 > 16777216) {
                    throw new IllegalArgumentException("The MAL export is larger than the 16 MB safety limit.");
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
        } finally {
        }
    }
}
