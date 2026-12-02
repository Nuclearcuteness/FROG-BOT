package p125O4;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.DocumentsContract;
import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p222a.AbstractC5852a;
import p293h7.InterfaceC7631D;

/* renamed from: O4.R0 */
/* loaded from: classes3.dex */
public final class C3318R0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ Context f11928q;

    /* renamed from: r */
    public final /* synthetic */ File f11929r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC3294L f11930s;

    /* renamed from: t */
    public final /* synthetic */ String f11931t;

    /* renamed from: u */
    public final /* synthetic */ String f11932u;

    /* renamed from: v */
    public final /* synthetic */ String f11933v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3318R0(Context context, File file, InterfaceC3294L interfaceC3294L, String str, String str2, String str3, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f11928q = context;
        this.f11929r = file;
        this.f11930s = interfaceC3294L;
        this.f11931t = str;
        this.f11932u = str2;
        this.f11933v = str3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3318R0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C3318R0(this.f11928q, this.f11929r, this.f11930s, this.f11931t, this.f11932u, this.f11933v, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        OutputStream openOutputStream;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        Context context = this.f11928q;
        AbstractC5444k.m9028h(context, "context");
        File file = this.f11929r;
        AbstractC5444k.m9028h(file, "source");
        InterfaceC3294L interfaceC3294L = this.f11930s;
        AbstractC5444k.m9028h(interfaceC3294L, "location");
        String str = this.f11931t;
        AbstractC5444k.m9028h(str, "seriesFolder");
        String str2 = this.f11932u;
        AbstractC5444k.m9028h(str2, "fileName");
        String str3 = this.f11933v;
        if (interfaceC3294L instanceof C3290K) {
            if (Build.VERSION.SDK_INT >= 29) {
                return AbstractC3265D2.m5791V(context, file, interfaceC3294L, str, str2, str3);
            }
            if (!C3266E.f11788a.m5836a(context)) {
                throw new IllegalStateException("Storage permission is needed to save files in Downloads on Android 9 and earlier.");
            }
            if (AbstractC5444k.m9023c(Environment.getExternalStorageState(), "mounted")) {
                return AbstractC3265D2.m5790U(context, file, new File(new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "Frog Anime"), str), str2, str3);
            }
            throw new IllegalStateException("Device storage is not currently available.");
        }
        if (interfaceC3294L instanceof C3286J) {
            if (Build.VERSION.SDK_INT >= 29) {
                return AbstractC3265D2.m5791V(context, file, interfaceC3294L, str, str2, str3);
            }
            throw new IllegalStateException("Removable MediaStore destinations require Android 10 or later.");
        }
        if (interfaceC3294L instanceof C3278H) {
            return AbstractC3265D2.m5790U(context, file, new File(new File(((C3278H) interfaceC3294L).f11817a, "Frog Anime"), str), str2, str3);
        }
        if (!(interfaceC3294L instanceof C3282I)) {
            throw new C0907f();
        }
        Uri parse = Uri.parse(((C3282I) interfaceC3294L).f11824a);
        Uri buildDocumentUriUsingTree = DocumentsContract.buildDocumentUriUsingTree(parse, DocumentsContract.getTreeDocumentId(parse));
        AbstractC5444k.m9025e(parse);
        AbstractC5444k.m9025e(buildDocumentUriUsingTree);
        Uri createDocument = DocumentsContract.createDocument(context.getContentResolver(), AbstractC3265D2.m5770A(context, parse, AbstractC3265D2.m5770A(context, parse, buildDocumentUriUsingTree, "Frog Anime"), str), str3, str2);
        if (createDocument == null) {
            throw new IllegalStateException(("The chosen folder would not accept " + str2 + ".").toString());
        }
        try {
            openOutputStream = context.getContentResolver().openOutputStream(createDocument);
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (openOutputStream == null) {
            throw new IllegalStateException("The chosen folder could not be opened for writing");
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                long m9683v = AbstractC5852a.m9683v(fileInputStream, openOutputStream);
                fileInputStream.close();
                openOutputStream.close();
                m7903z = Long.valueOf(m9683v);
                Throwable m1988a = C0914m.m1988a(m7903z);
                if (m1988a == null) {
                    String m5825q = AbstractC3265D2.m5825q(context, createDocument, AbstractC3265D2.f11786b);
                    if (m5825q != null) {
                        str2 = m5825q;
                    }
                    return new C3469y2(createDocument, str2);
                }
                try {
                    DocumentsContract.deleteDocument(context.getContentResolver(), createDocument);
                    throw m1988a;
                } catch (Throwable th2) {
                    AbstractC4759u.m7903z(th2);
                    throw m1988a;
                }
            } finally {
            }
        } finally {
        }
    }
}
