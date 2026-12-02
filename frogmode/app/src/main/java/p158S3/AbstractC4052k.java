package p158S3;

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import p020C2.C0445e;
import p140Q3.AbstractC3656a;
import p153R7.AbstractC4002a;

/* renamed from: S3.k */
/* loaded from: classes3.dex */
public abstract class AbstractC4052k {

    /* renamed from: a */
    public static final InterfaceC4054m f14833a;

    static {
        InterfaceC4054m c4046e;
        try {
            c4046e = new C0445e(25, (WebViewProviderFactoryBoundaryInterface) AbstractC4002a.m7163e(WebViewProviderFactoryBoundaryInterface.class, AbstractC3656a.m6816w()));
        } catch (ClassNotFoundException unused) {
            c4046e = new C4046e();
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e3) {
            throw new RuntimeException(e3);
        }
        f14833a = c4046e;
    }
}
