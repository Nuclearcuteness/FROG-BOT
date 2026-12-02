package p437y4;

import android.content.Context;
import android.util.AtomicFile;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Set;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0913l;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p091K4.C2029C7;
import p091K4.C2211P7;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7034a;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p333m0.AbstractC10108l;

/* renamed from: y4.c */
/* loaded from: classes.dex */
public final class C12192c extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public boolean f51455q;

    /* renamed from: r */
    public int f51456r;

    /* renamed from: s */
    public /* synthetic */ Object f51457s;

    /* renamed from: t */
    public final /* synthetic */ Context f51458t;

    /* renamed from: u */
    public final /* synthetic */ C2211P7 f51459u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12192c(Context context, C2211P7 c2211p7, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f51458t = context;
        this.f51459u = c2211p7;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12192c) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C12192c c12192c = new C12192c(this.f51458t, this.f51459u, interfaceC2717d);
        c12192c.f51457s = obj;
        return c12192c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00ae, code lost:
    
        if (r14 == r2) goto L32;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object m7903z;
        boolean z8;
        AtomicFile atomicFile;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f51456r;
        C0900B c0900b = C0900B.f3255a;
        C2211P7 c2211p7 = this.f51459u;
        try {
        } catch (Exception e3) {
            if (e3 instanceof CancellationException) {
                throw e3;
            }
            C3057n0.f11008a.m5419t("DubIndex CDN refresh failed; keeping local index", e3);
        }
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C12201f c12201f = C12201f.f51503a;
            Context context = this.f51458t;
            AbstractC5444k.m9025e(context);
            AtomicFile atomicFile2 = new AtomicFile(new File(context.getFilesDir(), "dub-index-overlay.json"));
            try {
                byte[] readFully = atomicFile2.readFully();
                AbstractC5444k.m9027g(readFully, "readFully(...)");
                m7903z = AbstractC10108l.m16136o0(new String(readFully, AbstractC7034a.f28352a));
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            boolean z9 = !(m7903z instanceof C0913l);
            C12201f c12201f2 = C12201f.f51503a;
            this.f51457s = atomicFile2;
            this.f51455q = z9;
            this.f51456r = 1;
            if (C12201f.m19381a(context, c2211p7, this) != enumC2975a) {
                z8 = z9;
                atomicFile = atomicFile2;
            }
            return enumC2975a;
        }
        if (i8 != 1) {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            atomicFile = (AtomicFile) this.f51457s;
            AbstractC4759u.m7881Y(obj);
            AtomicFile atomicFile3 = atomicFile;
            Set set = (Set) obj;
            C12201f c12201f3 = C12201f.f51503a;
            FileOutputStream startWrite = atomicFile3.startWrite();
            try {
                AbstractC5444k.m9025e(startWrite);
                byte[] bytes = AbstractC1147p.m2306R0(AbstractC1147p.m2323i1(set), ",", "[", "]", 0, null, null, 56).getBytes(AbstractC7034a.f28352a);
                AbstractC5444k.m9027g(bytes, "getBytes(...)");
                startWrite.write(bytes);
                atomicFile3.finishWrite(startWrite);
                C12201f c12201f4 = C12201f.f51503a;
                C12201f.f51504b.setValue(AbstractC1130L.m2242U(C12201f.m19382b(), set));
                C3057n0.f11008a.m5415e("DubIndex CDN loaded published=" + set.size() + " titles=" + C12201f.m19382b().size());
                return c0900b;
            } catch (Throwable th2) {
                atomicFile3.failWrite(startWrite);
                throw th2;
            }
        }
        boolean z10 = this.f51455q;
        AtomicFile atomicFile4 = (AtomicFile) this.f51457s;
        AbstractC4759u.m7881Y(obj);
        z8 = z10;
        atomicFile = atomicFile4;
        long currentTimeMillis = System.currentTimeMillis() - atomicFile.getBaseFile().lastModified();
        if (!z8 || 0 > currentTimeMillis || currentTimeMillis >= 86400000) {
            this.f51457s = atomicFile;
            this.f51456r = 2;
            obj = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2029C7(c2211p7, null), this);
        }
        return c0900b;
    }
}
