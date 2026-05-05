package org.apache.b.a;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;

/* JADX INFO: loaded from: classes2.dex */
class h implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Charset f18241a;

    public h(Charset charset) {
        this.f18241a = charset;
    }

    @Override // org.apache.b.a.s
    public boolean a(String str) {
        CharsetEncoder charsetEncoderNewEncoder = this.f18241a.newEncoder();
        charsetEncoderNewEncoder.onMalformedInput(CodingErrorAction.REPORT);
        charsetEncoderNewEncoder.onUnmappableCharacter(CodingErrorAction.REPORT);
        return charsetEncoderNewEncoder.canEncode(str);
    }

    @Override // org.apache.b.a.s
    public ByteBuffer b(String str) {
        CharsetEncoder charsetEncoderNewEncoder = this.f18241a.newEncoder();
        charsetEncoderNewEncoder.onMalformedInput(CodingErrorAction.REPORT);
        charsetEncoderNewEncoder.onUnmappableCharacter(CodingErrorAction.REPORT);
        CharBuffer charBufferWrap = CharBuffer.wrap(str);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(str.length() + ((str.length() + 1) / 2));
        while (true) {
            if (charBufferWrap.remaining() <= 0) {
                break;
            }
            CoderResult coderResultEncode = charsetEncoderNewEncoder.encode(charBufferWrap, byteBufferAllocate, true);
            if (coderResultEncode.isUnmappable() || coderResultEncode.isMalformed()) {
                if (coderResultEncode.length() * 6 > byteBufferAllocate.remaining()) {
                    byteBufferAllocate = t.a(byteBufferAllocate, byteBufferAllocate.position() + (coderResultEncode.length() * 6));
                }
                for (int i = 0; i < coderResultEncode.length(); i++) {
                    t.a(byteBufferAllocate, charBufferWrap.get());
                }
            } else if (coderResultEncode.isOverflow()) {
                byteBufferAllocate = t.a(byteBufferAllocate, 0);
            } else if (coderResultEncode.isUnderflow()) {
                charsetEncoderNewEncoder.flush(byteBufferAllocate);
                break;
            }
        }
        byteBufferAllocate.limit(byteBufferAllocate.position());
        byteBufferAllocate.rewind();
        return byteBufferAllocate;
    }

    @Override // org.apache.b.a.s
    public String a(byte[] bArr) throws IOException {
        return this.f18241a.newDecoder().onMalformedInput(CodingErrorAction.REPORT).onUnmappableCharacter(CodingErrorAction.REPORT).decode(ByteBuffer.wrap(bArr)).toString();
    }
}
