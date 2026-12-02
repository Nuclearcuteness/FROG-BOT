package p100L4;

import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p066H4.C1472y;
import p066H4.InterfaceC1439A;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: L4.c */
/* loaded from: classes3.dex */
public final class C2877c extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public File f10070q;

    /* renamed from: r */
    public int f10071r;

    /* renamed from: s */
    public final /* synthetic */ Context f10072s;

    /* renamed from: t */
    public final /* synthetic */ InputStream f10073t;

    /* renamed from: u */
    public final /* synthetic */ long f10074u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2877c(Context context, InputStream inputStream, long j8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f10072s = context;
        this.f10073t = inputStream;
        this.f10074u = j8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2877c) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2877c(this.f10072s, this.f10073t, this.f10074u, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0063, code lost:
    
        r7 = java.lang.Long.valueOf(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0067, code lost:
    
        r15 = 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00ec A[Catch: all -> 0x0015, TRY_LEAVE, TryCatch #3 {all -> 0x0015, blocks: (B:7:0x000d, B:15:0x00e8, B:17:0x00ec, B:20:0x0100), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0100 A[Catch: all -> 0x0015, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x0015, blocks: (B:7:0x000d, B:15:0x00e8, B:17:0x00ec, B:20:0x0100), top: B:2:0x0007 }] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        File file;
        File file2;
        long j8;
        Long valueOf;
        long j9;
        Object m5203a;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        File file3 = this.f10071r;
        try {
            if (file3 == 0) {
                AbstractC4759u.m7881Y(obj);
                Context applicationContext = this.f10072s.getApplicationContext();
                file = new File(applicationContext.getCacheDir(), "app-background-" + UUID.randomUUID() + ".upload");
                try {
                    InputStream inputStream = this.f10073t;
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        try {
                            C2889f c2889f = C2889f.f10383a;
                            byte[] bArr = new byte[65536];
                            long j10 = 0;
                            while (true) {
                                int read = inputStream.read(bArr);
                                j8 = this.f10074u;
                                if (read < 0) {
                                    break;
                                }
                                j9 = 0;
                                j10 += read;
                                if (j10 > j8) {
                                    valueOf = null;
                                    break;
                                }
                                fileOutputStream.write(bArr, 0, read);
                            }
                            fileOutputStream.close();
                            inputStream.close();
                            if (valueOf == null) {
                                C1472y c1472y = new C1472y("That photo is too large. Pick one under " + (j8 / 1048576) + " MB.", 413);
                                file.delete();
                                return c1472y;
                            }
                            if (valueOf.longValue() == j9) {
                                C1472y c1472y2 = new C1472y("That file was empty. Try another photo.", 400);
                                file.delete();
                                return c1472y2;
                            }
                            C2889f c2889f2 = C2889f.f10383a;
                            this.f10070q = file;
                            this.f10071r = 1;
                            m5203a = C2889f.m5203a(applicationContext, file, this);
                            if (m5203a == enumC2975a) {
                                return enumC2975a;
                            }
                        } finally {
                        }
                    } finally {
                    }
                } catch (Exception e3) {
                    e = e3;
                    file2 = file;
                    if (!(e instanceof CancellationException)) {
                    }
                } catch (Throwable th) {
                    th = th;
                    file3 = file;
                    file3.delete();
                    throw th;
                }
            } else {
                if (file3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                file2 = this.f10070q;
                try {
                    AbstractC4759u.m7881Y(obj);
                    file = file2;
                    m5203a = obj;
                } catch (Exception e8) {
                    e = e8;
                    if (!(e instanceof CancellationException)) {
                        throw e;
                    }
                    C3057n0.f11008a.m5419t("App background import failed", e);
                    C1472y c1472y3 = new C1472y("The photo could not be read. Try again, or pick another.", 500);
                    file2.delete();
                    return c1472y3;
                }
            }
            InterfaceC1439A interfaceC1439A = (InterfaceC1439A) m5203a;
            file.delete();
            return interfaceC1439A;
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
