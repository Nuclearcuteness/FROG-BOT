package p152R6;

import java.io.File;
import p195W6.AbstractC5444k;

/* renamed from: R6.g */
/* loaded from: classes3.dex */
public final class C3995g extends AbstractC3992d {

    /* renamed from: b */
    public boolean f14678b;

    /* renamed from: c */
    public File[] f14679c;

    /* renamed from: d */
    public int f14680d;

    /* renamed from: e */
    public final /* synthetic */ C3996h f14681e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3995g(C3996h c3996h, File file) {
        super(file);
        AbstractC5444k.m9028h(file, "rootDir");
        this.f14681e = c3996h;
    }

    @Override // p152R6.AbstractC3997i
    /* renamed from: a */
    public final File mo7137a() {
        boolean z8 = this.f14678b;
        File file = this.f14684a;
        C3996h c3996h = this.f14681e;
        if (!z8) {
            c3996h.f14683p.getClass();
            this.f14678b = true;
            return file;
        }
        File[] fileArr = this.f14679c;
        if (fileArr != null && this.f14680d >= fileArr.length) {
            c3996h.f14683p.getClass();
            return null;
        }
        if (fileArr == null) {
            File[] listFiles = file.listFiles();
            this.f14679c = listFiles;
            if (listFiles == null) {
                c3996h.f14683p.getClass();
            }
            File[] fileArr2 = this.f14679c;
            if (fileArr2 == null || fileArr2.length == 0) {
                c3996h.f14683p.getClass();
                return null;
            }
        }
        File[] fileArr3 = this.f14679c;
        AbstractC5444k.m9025e(fileArr3);
        int i8 = this.f14680d;
        this.f14680d = i8 + 1;
        return fileArr3[i8];
    }
}
