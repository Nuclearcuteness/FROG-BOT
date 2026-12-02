package p152R6;

import java.io.File;
import p195W6.AbstractC5444k;

/* renamed from: R6.e */
/* loaded from: classes3.dex */
public final class C3993e extends AbstractC3992d {

    /* renamed from: b */
    public boolean f14672b;

    /* renamed from: c */
    public File[] f14673c;

    /* renamed from: d */
    public int f14674d;

    /* renamed from: e */
    public boolean f14675e;

    /* renamed from: f */
    public final /* synthetic */ C3996h f14676f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3993e(C3996h c3996h, File file) {
        super(file);
        AbstractC5444k.m9028h(file, "rootDir");
        this.f14676f = c3996h;
    }

    @Override // p152R6.AbstractC3997i
    /* renamed from: a */
    public final File mo7137a() {
        boolean z8 = this.f14675e;
        File file = this.f14684a;
        C3996h c3996h = this.f14676f;
        if (!z8 && this.f14673c == null) {
            c3996h.f14683p.getClass();
            File[] listFiles = file.listFiles();
            this.f14673c = listFiles;
            if (listFiles == null) {
                c3996h.f14683p.getClass();
                this.f14675e = true;
            }
        }
        File[] fileArr = this.f14673c;
        if (fileArr != null && this.f14674d < fileArr.length) {
            AbstractC5444k.m9025e(fileArr);
            int i8 = this.f14674d;
            this.f14674d = i8 + 1;
            return fileArr[i8];
        }
        if (this.f14672b) {
            c3996h.f14683p.getClass();
            return null;
        }
        this.f14672b = true;
        return file;
    }
}
