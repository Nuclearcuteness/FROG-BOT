package p094K7;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import p034D7.C0643d;
import p050F6.AbstractC1125G;
import p068H7.AbstractC1496f;
import p449z7.C12470D;

/* renamed from: K7.c */
/* loaded from: classes.dex */
public abstract class AbstractC2728c {

    /* renamed from: a */
    public static final CopyOnWriteArraySet f9711a = new CopyOnWriteArraySet();

    /* renamed from: b */
    public static final Map f9712b;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Package r22 = C12470D.class.getPackage();
        String name = r22 != null ? r22.getName() : null;
        if (name != null) {
            linkedHashMap.put(name, "OkHttp");
        }
        linkedHashMap.put(C12470D.class.getName(), "okhttp.OkHttpClient");
        linkedHashMap.put(AbstractC1496f.class.getName(), "okhttp.Http2");
        linkedHashMap.put(C0643d.class.getName(), "okhttp.TaskRunner");
        linkedHashMap.put("okhttp3.mockwebserver.MockWebServer", "okhttp.MockWebServer");
        f9712b = AbstractC1125G.m2233l0(linkedHashMap);
    }
}
