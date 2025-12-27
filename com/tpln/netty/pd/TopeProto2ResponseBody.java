package com.tpln.netty.pd;

import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.UnknownFieldSet;
import com.google.protobuf.Descriptors.Descriptor;
import com.google.protobuf.Descriptors.FieldDescriptor;
import com.google.protobuf.Descriptors.FileDescriptor;
import com.google.protobuf.Descriptors.OneofDescriptor;
import com.google.protobuf.GeneratedMessageV3.BuilderParent;
import com.google.protobuf.GeneratedMessageV3.FieldAccessorTable;
import com.google.protobuf.GeneratedMessageV3.UnusedPrivateParameter;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class TopeProto2ResponseBody {
   private static FileDescriptor descriptor = FileDescriptor.internalBuildGeneratedFileFrom(
      new String[]{
         "\n\u001cTopeProto2ResponseBody.proto\"H\n\fResponseBody\u0012\u000b\n\u0003url\u0018\u0001 \u0002(\t\u0012\f\n\u0004data\u0018\u0002 \u0001(\f\u0012\f\n\u0004code\u0018\u0003 \u0001(\t\u0012\u000f\n\u0007message\u0018\u0004 \u0001(\tB\u001f\n\u001dcom.tope365.netty.core.entity"
      },
      new FileDescriptor[0]
   );
   private static final Descriptor internal_static_ResponseBody_descriptor;
   private static final FieldAccessorTable internal_static_ResponseBody_fieldAccessorTable;

   static {
      Descriptor var0 = (Descriptor)getDescriptor().getMessageTypes().get(0);
      internal_static_ResponseBody_descriptor = var0;
      internal_static_ResponseBody_fieldAccessorTable = new FieldAccessorTable(var0, new String[]{"Url", "Data", "Code", "Message"});
   }

   private TopeProto2ResponseBody() {
   }

   public static FileDescriptor getDescriptor() {
      return null;
   }

   public static void registerAllExtensions(ExtensionRegistry var0) {
   }

   public static void registerAllExtensions(ExtensionRegistryLite var0) {
   }

   public static final class ResponseBody extends GeneratedMessageV3 implements TopeProto2ResponseBody.ResponseBodyOrBuilder {
      public static final int CODE_FIELD_NUMBER = 3;
      public static final int DATA_FIELD_NUMBER = 2;
      private static final TopeProto2ResponseBody.ResponseBody DEFAULT_INSTANCE = new TopeProto2ResponseBody.ResponseBody();
      public static final int MESSAGE_FIELD_NUMBER = 4;
      @Deprecated
      public static final Parser<TopeProto2ResponseBody.ResponseBody> PARSER = new AbstractParser<TopeProto2ResponseBody.ResponseBody>() {
         public TopeProto2ResponseBody.ResponseBody parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return null;
         }
      };
      public static final int URL_FIELD_NUMBER = 1;
      private static final long serialVersionUID = 0L;
      private int bitField0_;
      private volatile Object code_;
      private ByteString data_;
      private byte memoizedIsInitialized = -1;
      private volatile Object message_;
      private volatile Object url_;

      private ResponseBody() {
         this.url_ = "";
         this.data_ = ByteString.EMPTY;
         this.code_ = "";
         this.message_ = "";
      }

      private ResponseBody(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
         //
         // Bytecode:
         // 00: aload 0
         // 01: invokespecial com/tpln/netty/pd/TopeProto2ResponseBody$ResponseBody.<init> ()V
         // 04: aload 2
         // 05: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
         // 08: pop
         // 09: invokestatic com/google/protobuf/UnknownFieldSet.newBuilder ()Lcom/google/protobuf/UnknownFieldSet$Builder;
         // 0c: astore 5
         // 0e: bipush 0
         // 0f: istore 3
         // 10: iload 3
         // 11: ifne db
         // 14: aload 1
         // 15: invokevirtual com/google/protobuf/CodedInputStream.readTag ()I
         // 18: istore 4
         // 1a: iload 4
         // 1c: ifeq ac
         // 1f: iload 4
         // 21: bipush 10
         // 23: if_icmpeq 93
         // 26: iload 4
         // 28: bipush 18
         // 2a: if_icmpeq 7e
         // 2d: iload 4
         // 2f: bipush 26
         // 31: if_icmpeq 65
         // 34: iload 4
         // 36: bipush 34
         // 38: if_icmpeq 4b
         // 3b: aload 0
         // 3c: aload 1
         // 3d: aload 5
         // 3f: aload 2
         // 40: iload 4
         // 42: invokevirtual com/google/protobuf/GeneratedMessageV3.parseUnknownField (Lcom/google/protobuf/CodedInputStream;Lcom/google/protobuf/UnknownFieldSet$Builder;Lcom/google/protobuf/ExtensionRegistryLite;I)Z
         // 45: ifne 10
         // 48: goto ac
         // 4b: aload 1
         // 4c: invokevirtual com/google/protobuf/CodedInputStream.readBytes ()Lcom/google/protobuf/ByteString;
         // 4f: astore 6
         // 51: aload 0
         // 52: aload 0
         // 53: getfield com/tpln/netty/pd/TopeProto2ResponseBody$ResponseBody.bitField0_ I
         // 56: bipush 8
         // 58: ior
         // 59: putfield com/tpln/netty/pd/TopeProto2ResponseBody$ResponseBody.bitField0_ I
         // 5c: aload 0
         // 5d: aload 6
         // 5f: putfield com/tpln/netty/pd/TopeProto2ResponseBody$ResponseBody.message_ Ljava/lang/Object;
         // 62: goto 10
         // 65: aload 1
         // 66: invokevirtual com/google/protobuf/CodedInputStream.readBytes ()Lcom/google/protobuf/ByteString;
         // 69: astore 6
         // 6b: aload 0
         // 6c: aload 0
         // 6d: getfield com/tpln/netty/pd/TopeProto2ResponseBody$ResponseBody.bitField0_ I
         // 70: bipush 4
         // 71: ior
         // 72: putfield com/tpln/netty/pd/TopeProto2ResponseBody$ResponseBody.bitField0_ I
         // 75: aload 0
         // 76: aload 6
         // 78: putfield com/tpln/netty/pd/TopeProto2ResponseBody$ResponseBody.code_ Ljava/lang/Object;
         // 7b: goto 10
         // 7e: aload 0
         // 7f: aload 0
         // 80: getfield com/tpln/netty/pd/TopeProto2ResponseBody$ResponseBody.bitField0_ I
         // 83: bipush 2
         // 84: ior
         // 85: putfield com/tpln/netty/pd/TopeProto2ResponseBody$ResponseBody.bitField0_ I
         // 88: aload 0
         // 89: aload 1
         // 8a: invokevirtual com/google/protobuf/CodedInputStream.readBytes ()Lcom/google/protobuf/ByteString;
         // 8d: putfield com/tpln/netty/pd/TopeProto2ResponseBody$ResponseBody.data_ Lcom/google/protobuf/ByteString;
         // 90: goto 10
         // 93: aload 1
         // 94: invokevirtual com/google/protobuf/CodedInputStream.readBytes ()Lcom/google/protobuf/ByteString;
         // 97: astore 6
         // 99: aload 0
         // 9a: bipush 1
         // 9b: aload 0
         // 9c: getfield com/tpln/netty/pd/TopeProto2ResponseBody$ResponseBody.bitField0_ I
         // 9f: ior
         // a0: putfield com/tpln/netty/pd/TopeProto2ResponseBody$ResponseBody.bitField0_ I
         // a3: aload 0
         // a4: aload 6
         // a6: putfield com/tpln/netty/pd/TopeProto2ResponseBody$ResponseBody.url_ Ljava/lang/Object;
         // a9: goto 10
         // ac: bipush 1
         // ad: istore 3
         // ae: goto 10
         // b1: astore 1
         // b2: goto cc
         // b5: astore 2
         // b6: new com/google/protobuf/InvalidProtocolBufferException
         // b9: astore 1
         // ba: aload 1
         // bb: aload 2
         // bc: invokespecial com/google/protobuf/InvalidProtocolBufferException.<init> (Ljava/io/IOException;)V
         // bf: aload 1
         // c0: aload 0
         // c1: invokevirtual com/google/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lcom/google/protobuf/MessageLite;)Lcom/google/protobuf/InvalidProtocolBufferException;
         // c4: athrow
         // c5: astore 1
         // c6: aload 1
         // c7: aload 0
         // c8: invokevirtual com/google/protobuf/InvalidProtocolBufferException.setUnfinishedMessage (Lcom/google/protobuf/MessageLite;)Lcom/google/protobuf/InvalidProtocolBufferException;
         // cb: athrow
         // cc: aload 0
         // cd: aload 5
         // cf: invokevirtual com/google/protobuf/UnknownFieldSet$Builder.build ()Lcom/google/protobuf/UnknownFieldSet;
         // d2: putfield com/google/protobuf/GeneratedMessageV3.unknownFields Lcom/google/protobuf/UnknownFieldSet;
         // d5: aload 0
         // d6: invokevirtual com/google/protobuf/GeneratedMessageV3.makeExtensionsImmutable ()V
         // d9: aload 1
         // da: athrow
         // db: aload 0
         // dc: aload 5
         // de: invokevirtual com/google/protobuf/UnknownFieldSet$Builder.build ()Lcom/google/protobuf/UnknownFieldSet;
         // e1: putfield com/google/protobuf/GeneratedMessageV3.unknownFields Lcom/google/protobuf/UnknownFieldSet;
         // e4: aload 0
         // e5: invokevirtual com/google/protobuf/GeneratedMessageV3.makeExtensionsImmutable ()V
         // e8: return
      }

      private ResponseBody(com.google.protobuf.GeneratedMessageV3.Builder<?> var1) {
         super(var1);
      }

      public static TopeProto2ResponseBody.ResponseBody getDefaultInstance() {
         return DEFAULT_INSTANCE;
      }

      public static final Descriptor getDescriptor() {
         return TopeProto2ResponseBody.access$000();
      }

      public static TopeProto2ResponseBody.ResponseBody.Builder newBuilder() {
         return DEFAULT_INSTANCE.toBuilder();
      }

      public static TopeProto2ResponseBody.ResponseBody.Builder newBuilder(TopeProto2ResponseBody.ResponseBody var0) {
         return DEFAULT_INSTANCE.toBuilder().mergeFrom(var0);
      }

      public static TopeProto2ResponseBody.ResponseBody parseDelimitedFrom(InputStream var0) throws IOException {
         return (TopeProto2ResponseBody.ResponseBody)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0);
      }

      public static TopeProto2ResponseBody.ResponseBody parseDelimitedFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
         return (TopeProto2ResponseBody.ResponseBody)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0, var1);
      }

      public static TopeProto2ResponseBody.ResponseBody parseFrom(ByteString var0) throws InvalidProtocolBufferException {
         return (TopeProto2ResponseBody.ResponseBody)PARSER.parseFrom(var0);
      }

      public static TopeProto2ResponseBody.ResponseBody parseFrom(ByteString var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
         return (TopeProto2ResponseBody.ResponseBody)PARSER.parseFrom(var0, var1);
      }

      public static TopeProto2ResponseBody.ResponseBody parseFrom(CodedInputStream var0) throws IOException {
         return (TopeProto2ResponseBody.ResponseBody)GeneratedMessageV3.parseWithIOException(PARSER, var0);
      }

      public static TopeProto2ResponseBody.ResponseBody parseFrom(CodedInputStream var0, ExtensionRegistryLite var1) throws IOException {
         return (TopeProto2ResponseBody.ResponseBody)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
      }

      public static TopeProto2ResponseBody.ResponseBody parseFrom(InputStream var0) throws IOException {
         return (TopeProto2ResponseBody.ResponseBody)GeneratedMessageV3.parseWithIOException(PARSER, var0);
      }

      public static TopeProto2ResponseBody.ResponseBody parseFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
         return (TopeProto2ResponseBody.ResponseBody)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
      }

      public static TopeProto2ResponseBody.ResponseBody parseFrom(ByteBuffer var0) throws InvalidProtocolBufferException {
         return (TopeProto2ResponseBody.ResponseBody)PARSER.parseFrom(var0);
      }

      public static TopeProto2ResponseBody.ResponseBody parseFrom(ByteBuffer var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
         return (TopeProto2ResponseBody.ResponseBody)PARSER.parseFrom(var0, var1);
      }

      public static TopeProto2ResponseBody.ResponseBody parseFrom(byte[] var0) throws InvalidProtocolBufferException {
         return (TopeProto2ResponseBody.ResponseBody)PARSER.parseFrom(var0);
      }

      public static TopeProto2ResponseBody.ResponseBody parseFrom(byte[] var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
         return (TopeProto2ResponseBody.ResponseBody)PARSER.parseFrom(var0, var1);
      }

      public static Parser<TopeProto2ResponseBody.ResponseBody> parser() {
         return PARSER;
      }

      @Override
      public boolean equals(Object var1) {
         if (var1 == this) {
            return true;
         } else if (!(var1 instanceof TopeProto2ResponseBody.ResponseBody)) {
            return super.equals(var1);
         } else {
            var1 = var1;
            if (this.hasUrl() != var1.hasUrl()) {
               return false;
            } else if (this.hasUrl() && !this.getUrl().equals(var1.getUrl())) {
               return false;
            } else if (this.hasData() != var1.hasData()) {
               return false;
            } else if (this.hasData() && !this.getData().equals(var1.getData())) {
               return false;
            } else if (this.hasCode() != var1.hasCode()) {
               return false;
            } else if (this.hasCode() && !this.getCode().equals(var1.getCode())) {
               return false;
            } else if (this.hasMessage() != var1.hasMessage()) {
               return false;
            } else {
               return this.hasMessage() && !this.getMessage().equals(var1.getMessage()) ? false : super.unknownFields.equals(var1.unknownFields);
            }
         }
      }

      @Override
      public String getCode() {
         ByteString var1 = (ByteString)this.code_;
         if (var1 instanceof String) {
            return (String)var1;
         } else {
            var1 = var1;
            String var2 = var1.toStringUtf8();
            if (var1.isValidUtf8()) {
               this.code_ = var2;
            }

            return var2;
         }
      }

      @Override
      public ByteString getCodeBytes() {
         ByteString var1 = (ByteString)this.code_;
         if (var1 instanceof String) {
            var1 = ByteString.copyFromUtf8((String)var1);
            this.code_ = var1;
            return var1;
         } else {
            return var1;
         }
      }

      @Override
      public ByteString getData() {
         return this.data_;
      }

      public TopeProto2ResponseBody.ResponseBody getDefaultInstanceForType() {
         return DEFAULT_INSTANCE;
      }

      @Override
      public String getMessage() {
         ByteString var1 = (ByteString)this.message_;
         if (var1 instanceof String) {
            return (String)var1;
         } else {
            var1 = var1;
            String var2 = var1.toStringUtf8();
            if (var1.isValidUtf8()) {
               this.message_ = var2;
            }

            return var2;
         }
      }

      @Override
      public ByteString getMessageBytes() {
         ByteString var1 = (ByteString)this.message_;
         if (var1 instanceof String) {
            var1 = ByteString.copyFromUtf8((String)var1);
            this.message_ = var1;
            return var1;
         } else {
            return var1;
         }
      }

      public Parser<TopeProto2ResponseBody.ResponseBody> getParserForType() {
         return PARSER;
      }

      public int getSerializedSize() {
         int var1 = super.memoizedSize;
         if (var1 != -1) {
            return var1;
         } else {
            int var2 = 0;
            if ((this.bitField0_ & 1) != 0) {
               var2 = 0 + GeneratedMessageV3.computeStringSize(1, this.url_);
            }

            var1 = var2;
            if ((this.bitField0_ & 2) != 0) {
               var1 = var2 + CodedOutputStream.computeBytesSize(2, this.data_);
            }

            var2 = var1;
            if ((this.bitField0_ & 4) != 0) {
               var2 = var1 + GeneratedMessageV3.computeStringSize(3, this.code_);
            }

            var1 = var2;
            if ((this.bitField0_ & 8) != 0) {
               var1 = var2 + GeneratedMessageV3.computeStringSize(4, this.message_);
            }

            var1 += super.unknownFields.getSerializedSize();
            super.memoizedSize = var1;
            return var1;
         }
      }

      public final UnknownFieldSet getUnknownFields() {
         return super.unknownFields;
      }

      @Override
      public String getUrl() {
         ByteString var1 = (ByteString)this.url_;
         if (var1 instanceof String) {
            return (String)var1;
         } else {
            var1 = var1;
            String var2 = var1.toStringUtf8();
            if (var1.isValidUtf8()) {
               this.url_ = var2;
            }

            return var2;
         }
      }

      @Override
      public ByteString getUrlBytes() {
         ByteString var1 = (ByteString)this.url_;
         if (var1 instanceof String) {
            var1 = ByteString.copyFromUtf8((String)var1);
            this.url_ = var1;
            return var1;
         } else {
            return var1;
         }
      }

      @Override
      public boolean hasCode() {
         boolean var1;
         if ((this.bitField0_ & 4) != 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      @Override
      public boolean hasData() {
         boolean var1;
         if ((this.bitField0_ & 2) != 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      @Override
      public boolean hasMessage() {
         boolean var1;
         if ((this.bitField0_ & 8) != 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      @Override
      public boolean hasUrl() {
         int var1 = this.bitField0_;
         boolean var2 = true;
         if ((var1 & 1) == 0) {
            var2 = false;
         }

         return var2;
      }

      @Override
      public int hashCode() {
         int var1 = super.memoizedHashCode;
         if (var1 != 0) {
            return var1;
         } else {
            var1 = 779 + getDescriptor().hashCode();
            int var2 = var1;
            if (this.hasUrl()) {
               var2 = (var1 * 37 + 1) * 53 + this.getUrl().hashCode();
            }

            var1 = var2;
            if (this.hasData()) {
               var1 = (var2 * 37 + 2) * 53 + this.getData().hashCode();
            }

            var2 = var1;
            if (this.hasCode()) {
               var2 = (var1 * 37 + 3) * 53 + this.getCode().hashCode();
            }

            var1 = var2;
            if (this.hasMessage()) {
               var1 = (var2 * 37 + 4) * 53 + this.getMessage().hashCode();
            }

            var1 = var1 * 29 + super.unknownFields.hashCode();
            super.memoizedHashCode = var1;
            return var1;
         }
      }

      protected FieldAccessorTable internalGetFieldAccessorTable() {
         return TopeProto2ResponseBody.access$100()
            .ensureFieldAccessorsInitialized(TopeProto2ResponseBody.ResponseBody.class, TopeProto2ResponseBody.ResponseBody.Builder.class);
      }

      public final boolean isInitialized() {
         byte var1 = this.memoizedIsInitialized;
         if (var1 == 1) {
            return true;
         } else if (var1 == 0) {
            return false;
         } else if (!this.hasUrl()) {
            this.memoizedIsInitialized = 0;
            return false;
         } else {
            this.memoizedIsInitialized = 1;
            return true;
         }
      }

      public TopeProto2ResponseBody.ResponseBody.Builder newBuilderForType() {
         return newBuilder();
      }

      protected TopeProto2ResponseBody.ResponseBody.Builder newBuilderForType(BuilderParent var1) {
         return new TopeProto2ResponseBody.ResponseBody.Builder(var1);
      }

      protected Object newInstance(UnusedPrivateParameter var1) {
         return new TopeProto2ResponseBody.ResponseBody();
      }

      public TopeProto2ResponseBody.ResponseBody.Builder toBuilder() {
         TopeProto2ResponseBody.ResponseBody.Builder var1;
         if (this == DEFAULT_INSTANCE) {
            var1 = new TopeProto2ResponseBody.ResponseBody.Builder();
         } else {
            var1 = new TopeProto2ResponseBody.ResponseBody.Builder().mergeFrom(this);
         }

         return var1;
      }

      public void writeTo(CodedOutputStream var1) throws IOException {
         if ((this.bitField0_ & 1) != 0) {
            GeneratedMessageV3.writeString(var1, 1, this.url_);
         }

         if ((this.bitField0_ & 2) != 0) {
            var1.writeBytes(2, this.data_);
         }

         if ((this.bitField0_ & 4) != 0) {
            GeneratedMessageV3.writeString(var1, 3, this.code_);
         }

         if ((this.bitField0_ & 8) != 0) {
            GeneratedMessageV3.writeString(var1, 4, this.message_);
         }

         super.unknownFields.writeTo(var1);
      }

      public static final class Builder
         extends com.google.protobuf.GeneratedMessageV3.Builder<TopeProto2ResponseBody.ResponseBody.Builder>
         implements TopeProto2ResponseBody.ResponseBodyOrBuilder {
         private int bitField0_;
         private Object code_;
         private ByteString data_;
         private Object message_;
         private Object url_;

         private Builder() {
         }

         private Builder(BuilderParent var1) {
         }

         public static final Descriptor getDescriptor() {
            return null;
         }

         private void maybeForceBuilderInitialization() {
         }

         public TopeProto2ResponseBody.ResponseBody.Builder addRepeatedField(FieldDescriptor var1, Object var2) {
            return null;
         }

         public TopeProto2ResponseBody.ResponseBody build() {
            return null;
         }

         public TopeProto2ResponseBody.ResponseBody buildPartial() {
            return null;
         }

         public TopeProto2ResponseBody.ResponseBody.Builder clear() {
            return null;
         }

         public TopeProto2ResponseBody.ResponseBody.Builder clearCode() {
            return null;
         }

         public TopeProto2ResponseBody.ResponseBody.Builder clearData() {
            return null;
         }

         public TopeProto2ResponseBody.ResponseBody.Builder clearField(FieldDescriptor var1) {
            return null;
         }

         public TopeProto2ResponseBody.ResponseBody.Builder clearMessage() {
            return null;
         }

         public TopeProto2ResponseBody.ResponseBody.Builder clearOneof(OneofDescriptor var1) {
            return null;
         }

         public TopeProto2ResponseBody.ResponseBody.Builder clearUrl() {
            return null;
         }

         public TopeProto2ResponseBody.ResponseBody.Builder clone() {
            return null;
         }

         @Override
         public String getCode() {
            return null;
         }

         @Override
         public ByteString getCodeBytes() {
            return null;
         }

         @Override
         public ByteString getData() {
            return null;
         }

         public TopeProto2ResponseBody.ResponseBody getDefaultInstanceForType() {
            return null;
         }

         public Descriptor getDescriptorForType() {
            return null;
         }

         @Override
         public String getMessage() {
            return null;
         }

         @Override
         public ByteString getMessageBytes() {
            return null;
         }

         @Override
         public String getUrl() {
            return null;
         }

         @Override
         public ByteString getUrlBytes() {
            return null;
         }

         @Override
         public boolean hasCode() {
            return false;
         }

         @Override
         public boolean hasData() {
            return false;
         }

         @Override
         public boolean hasMessage() {
            return false;
         }

         @Override
         public boolean hasUrl() {
            return false;
         }

         protected FieldAccessorTable internalGetFieldAccessorTable() {
            return null;
         }

         public final boolean isInitialized() {
            return false;
         }

         public TopeProto2ResponseBody.ResponseBody.Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            return null;
         }

         public TopeProto2ResponseBody.ResponseBody.Builder mergeFrom(Message var1) {
            return null;
         }

         public TopeProto2ResponseBody.ResponseBody.Builder mergeFrom(TopeProto2ResponseBody.ResponseBody var1) {
            return null;
         }

         public final TopeProto2ResponseBody.ResponseBody.Builder mergeUnknownFields(UnknownFieldSet var1) {
            return null;
         }

         public TopeProto2ResponseBody.ResponseBody.Builder setCode(String var1) {
            return null;
         }

         public TopeProto2ResponseBody.ResponseBody.Builder setCodeBytes(ByteString var1) {
            return null;
         }

         public TopeProto2ResponseBody.ResponseBody.Builder setData(ByteString var1) {
            return null;
         }

         public TopeProto2ResponseBody.ResponseBody.Builder setField(FieldDescriptor var1, Object var2) {
            return null;
         }

         public TopeProto2ResponseBody.ResponseBody.Builder setMessage(String var1) {
            return null;
         }

         public TopeProto2ResponseBody.ResponseBody.Builder setMessageBytes(ByteString var1) {
            return null;
         }

         public TopeProto2ResponseBody.ResponseBody.Builder setRepeatedField(FieldDescriptor var1, int var2, Object var3) {
            return null;
         }

         public final TopeProto2ResponseBody.ResponseBody.Builder setUnknownFields(UnknownFieldSet var1) {
            return null;
         }

         public TopeProto2ResponseBody.ResponseBody.Builder setUrl(String var1) {
            return null;
         }

         public TopeProto2ResponseBody.ResponseBody.Builder setUrlBytes(ByteString var1) {
            return null;
         }
      }
   }

   public interface ResponseBodyOrBuilder extends MessageOrBuilder {
      String getCode();

      ByteString getCodeBytes();

      ByteString getData();

      String getMessage();

      ByteString getMessageBytes();

      String getUrl();

      ByteString getUrlBytes();

      boolean hasCode();

      boolean hasData();

      boolean hasMessage();

      boolean hasUrl();
   }
}
