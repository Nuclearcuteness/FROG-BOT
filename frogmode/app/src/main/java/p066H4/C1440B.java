package p066H4;

import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: H4.B */
/* loaded from: classes3.dex */
public final class C1440B extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public File f5040q;

    /* renamed from: r */
    public int f5041r;

    /* renamed from: s */
    public final /* synthetic */ Context f5042s;

    /* renamed from: t */
    public final /* synthetic */ InputStream f5043t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1440B(Context context, InputStream inputStream, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f5042s = context;
        this.f5043t = inputStream;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C1440B) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C1440B(this.f5042s, this.f5043t, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x005b, code lost:
    
        r5 = java.lang.Long.valueOf(r8);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00c3 A[Catch: all -> 0x0010, TRY_LEAVE, TryCatch #0 {all -> 0x0010, blocks: (B:7:0x000b, B:8:0x00a6, B:14:0x00bf, B:16:0x00c3, B:19:0x00d7), top: B:2:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00d7 A[Catch: all -> 0x0010, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0010, blocks: (B:7:0x000b, B:8:0x00a6, B:14:0x00bf, B:16:0x00c3, B:19:0x00d7), top: B:2:0x0005 }] */
    /* JADX WARN: Type inference failed for: r0v0, types: [L6.a, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v2 */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        File file;
        Long valueOf;
        File file2 = EnumC2975a.f10724m;
        int i8 = this.f5041r;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                Context applicationContext = this.f5042s.getApplicationContext();
                File file3 = new File(applicationContext.getCacheDir(), "profile-picture-" + UUID.randomUUID() + ".upload");
                try {
                    InputStream inputStream = this.f5043t;
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file3);
                        try {
                            byte[] bArr = new byte[65536];
                            long j8 = 0;
                            while (true) {
                                int read = inputStream.read(bArr);
                                if (read < 0) {
                                    break;
                                }
                                j8 += read;
                                if (j8 > 1048576) {
                                    valueOf = null;
                                    break;
                                }
                                fileOutputStream.write(bArr, 0, read);
                            }
                            fileOutputStream.close();
                            inputStream.close();
                            if (valueOf == null) {
                                C1472y c1472y = new C1472y("That photo is too large. Pick one under 1 MB.", 413);
                                file3.delete();
                                return c1472y;
                            }
                            if (valueOf.longValue() == 0) {
                                C1472y c1472y2 = new C1472y("That file was empty. Try another photo.", 400);
                                file3.delete();
                                return c1472y2;
                            }
                            this.f5040q = file3;
                            this.f5041r = 1;
                            obj = C1444F.m3137a(applicationContext, file3, this);
                            if (obj == file2) {
                                return file2;
                            }
                            file = file3;
                        } finally {
                        }
                    } finally {
                    }
                } catch (Exception e3) {
                    e = e3;
                    file = file3;
                    if (!(e instanceof CancellationException)) {
                    }
                } catch (Throwable th) {
                    th = th;
                    file2 = file3;
                    file2.delete();
                    throw th;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                file = this.f5040q;
                try {
                    AbstractC4759u.m7881Y(obj);
                } catch (Exception e8) {
                    e = e8;
                    if (!(e instanceof CancellationException)) {
                        throw e;
                    }
                    C3057n0.f11008a.m5419t("Profile picture import failed", e);
                    C1472y c1472y3 = new C1472y("The photo could not be read. Try again, or pick another.", 500);
                    file.delete();
                    return c1472y3;
                }
            }
            InterfaceC1439A interfaceC1439A = (InterfaceC1439A) obj;
            file.delete();
            return interfaceC1439A;
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
