;;
;; AllBinary Open License Version 1
;; Copyright (c) 2011 AllBinary
;; 
;; By agreeing to this license you and any business entity you represent are
;; legally bound to the AllBinary Open License Version 1 legal agreement.
;; 
;; You may obtain the AllBinary Open License Version 1 legal agreement from
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository.
;; 
;; Created By: Travis Berthelot
;;   
;; Generated Code Do Not Modify
;; package org.allbinary.logic.visual.transform

(ns BasicTransformer (:require-macros [JR]))

(JR/register 'BasicTransformer 'AbTransformer '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :streamUtil nil)
  (JR/fdefault this :abeClientInformation nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :streamUtil (JR/scall 'StreamUtil :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_abeClientInformation p_transformInfoInterface]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_transformInfoInterface (volatile! p_transformInfoInterface)]
        (AbTransformer/jinit_1 this @l_transformInfoInterface) (jinitfields this)
        (JR/fset this :abeClientInformation @l_abeClientInformation)
        (JR/invoke this :jm_setTemplateAsInputStream_0))
  this)

(defn jnew_2 [p_abeClientInformation p_transformInfoInterface ]
  (let [o (JR/alloc 'BasicTransformer)] (jinit_2 o p_abeClientInformation p_transformInfoInterface) o))

    
(defn jm_setEncryptedTemplateFileAsInputStream_1 [this p_file]
  (let [ l_file (volatile! p_file) l_outputStream (volatile! nil) l_inputStream (volatile! nil) l_abCrypt (volatile! nil) l_decrypted (volatile! nil) l_stringBuffer (volatile! nil) l_e (volatile! nil)]
        (vreset! l_outputStream nil)
        (vreset! l_inputStream nil)
        (try (do
            (vreset! l_outputStream (JR/jvm-new java.io.ByteArrayOutputStream))
            (vreset! l_inputStream (JR/scall 'AbFileInputStream :jm_createFromAbFile_1 @l_file))
            (vreset! l_outputStream (JR/invoke (JR/fget this :streamUtil) :jm_get_3 @l_inputStream @l_outputStream (JR/anew "BYTE" 1 16384)))
            (vreset! l_abCrypt (AbCrypt/jnew_2 (JR/sget 'KeySpecFactory "DESEDE") (JR/invoke (JR/scall 'AbKeys :jm_getInstance_0) :jm_getKey_2 (JR/fget this :abeClientInformation) (JR/invoke @l_file :jm_getAbsolutePath_0))))
            (vreset! l_decrypted (JR/invoke @l_abCrypt :jm_decrypt_1 (JR/invoke @l_outputStream :jm_toByteArray_0)))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORY))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Decrypted Template: \n") (JR/s (JR/new-string @l_decrypted))) this "setEncryptedTemplateFileAsInputStream(file)")))
            (JR/invoke this :jm_setInputStream_1 (JR/jvm-new java.io.ByteArrayInputStream @l_decrypted))
            (JR/invoke this :jm_setURIResolver_1 (BasicUriResolver/jnew_1 (JR/fget (JR/scall 'TransformInfoTemplateData :jm_getInstance_0) :ENCRYPTED_EXTENSION))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORYERROR))
                (do
                (vreset! l_stringBuffer (StringMaker/jnew_0))
                (JR/invoke @l_stringBuffer :jm_append_1 "Failed to get Encrypted File: ")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_file :jm_getPath_0))
                (JR/invoke @l_stringBuffer :jm_append_1 " \nName:")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_file :jm_getName_0))
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/to-string-of @l_stringBuffer) this "setEncryptedTemplateFileAsInputStream()" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))
            (finally
            (JR/invoke (JR/fget this :streamUtil) :jm_close_1 @l_outputStream)
            (JR/invoke (JR/fget this :streamUtil) :jm_close_1 @l_inputStream)))))
(JR/signature 'BasicTransformer :jm_setEncryptedTemplateFileAsInputStream_1 "Lorg/allbinary/logic/io/file/AbFile;" 'jm_setEncryptedTemplateFileAsInputStream_1)

    
(defn jm_setEncryptedTemplateAsInputStream_0 [this]
  (let [ l_outputStream (volatile! nil) l_inputStream (volatile! nil) l_abCrypt (volatile! nil) l_decrypted (volatile! nil) l_e (volatile! nil)]
        (vreset! l_outputStream nil)
        (vreset! l_inputStream nil)
        (try (do
            (vreset! l_outputStream (JR/jvm-new java.io.ByteArrayOutputStream))
            (vreset! l_inputStream (JR/jvm-new java.io.ByteArrayInputStream (JR/invoke (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getTemplate_0) :jm_getBytes_0)))
            (vreset! l_outputStream (JR/invoke (JR/fget this :streamUtil) :jm_get_3 @l_inputStream @l_outputStream (JR/anew "BYTE" 1 16384)))
            (vreset! l_abCrypt (AbCrypt/jnew_2 (JR/sget 'KeySpecFactory "DESEDE") (JR/invoke (JR/scall 'AbKeys :jm_getInstance_0) :jm_getKey_2 (JR/fget this :abeClientInformation) (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getName_0))))
            (vreset! l_decrypted (JR/invoke @l_abCrypt :jm_decrypt_1 (JR/invoke @l_outputStream :jm_toByteArray_0)))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORY))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Decrypted Template: \n") (JR/s (JR/to-string-of @l_decrypted))) this "setEncryptedTemplateAsInputStream()")))
            (JR/invoke this :jm_setInputStream_1 (JR/jvm-new java.io.ByteArrayInputStream @l_decrypted))
            (JR/invoke this :jm_setURIResolver_1 (BasicUriResolver/jnew_1 (JR/fget (JR/scall 'TransformInfoTemplateData :jm_getInstance_0) :ENCRYPTED_EXTENSION))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORYERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (str (JR/s "Failed to set with template: ") (JR/s (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getTemplateFilePath_0))) this "setEncryptedTemplateFileAsInputStream()" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))
            (finally
            (JR/invoke (JR/fget this :streamUtil) :jm_close_1 @l_outputStream)
            (JR/invoke (JR/fget this :streamUtil) :jm_close_1 @l_inputStream)))))

    
(defn jm_setTemplateAsInputStream_0 [this]
  (let [ l_inputStream (volatile! nil) l_outputStream (volatile! nil) l_transformInfoTemplateData (volatile! nil) l_pathUtil (volatile! nil) l_extension (volatile! nil) l_filePath (volatile! nil) l_stringBuffer (volatile! nil) l_file (volatile! nil) l_encFile (volatile! nil) l_e (volatile! nil)](JR/method
        (vreset! l_inputStream nil)
        (vreset! l_outputStream nil)
        (try (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORY))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_log_0) this "setTemplateAsInputStream()")))
            (vreset! l_transformInfoTemplateData (JR/scall 'TransformInfoTemplateData :jm_getInstance_0))
            (vreset! l_pathUtil (JR/scall 'PathUtil :jm_getInstance_0))
            (if (some? (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getTemplateFilePath_0))
                (do
                (vreset! l_extension (JR/invoke @l_pathUtil :jm_getExtensionWithAbPath_1 (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getTemplateFilePath_0)))
                (vreset! l_filePath (JR/invoke @l_pathUtil :jm_getWithoutExtensionWithAbPath_1 (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getTemplateFilePath_0)))
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORY))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_log_0) this "setTemplateAsInputStream()")))
                (if (== (JR/invoke @l_extension :jm_compareTo_1 (JR/fget @l_transformInfoTemplateData :UNCRYPTED_EXTENSION)) 0)
                    (do
                    (vreset! l_stringBuffer (StringMaker/jnew_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 @l_filePath)
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :EXTENSION_SEP))
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_transformInfoTemplateData :ENCRYPTED_EXTENSION))
                    (vreset! l_encFile (JR/scall 'AbFile :jm_createAbFile_1 (JR/to-string-of @l_stringBuffer)))
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORY))
                        (do
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_log_0) this "setTemplateAsInputStream()")))
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORY))
                        (do
                        (vreset! l_stringBuffer (StringMaker/jnew_0))
                        (JR/invoke @l_stringBuffer :jm_append_1 "Encrypted Template File isFile=")
                        (JR/invoke @l_stringBuffer :jm_appendboolean_1 (JR/invoke @l_encFile :jm_isFile_0))
                        (JR/invoke @l_stringBuffer :jm_append_1 "\nEncTemplateFilePath: ")
                        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_encFile :jm_getPath_0))
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "setTemplateAsInputStream()")))
                    (if (JR/invoke @l_encFile :jm_isFile_0)
                        (do
                        (JR/invoke this :jm_setEncryptedTemplateFileAsInputStream_1 @l_encFile)
                        (JR/jreturn))
                        (do
                        (vreset! l_file (JR/scall 'AbFile :jm_createAbFileFromAbPath_1 (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getTemplateFilePath_0)))
                        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORY))
                            (do
                            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_log_0) this "setTemplateAsInputStream()")))
                        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORY))
                            (do
                            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Template File isFile=") (JR/s (JR/invoke @l_file :jm_isFile_0))) this "setTemplateAsInputStream()")))
                        (if (JR/invoke @l_file :jm_isFile_0)
                            (do
                            (vreset! l_inputStream (JR/scall 'AbFileInputStream :jm_createFromAbFile_1 @l_file))
                            (vreset! l_outputStream (JR/jvm-new java.io.ByteArrayOutputStream))
                            (vreset! l_outputStream (JR/invoke (JR/fget this :streamUtil) :jm_get_3 @l_inputStream @l_outputStream (JR/anew "BYTE" 1 16384)))
                            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORY))
                                (do
                                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Template: ") (JR/s (JR/to-string-of @l_outputStream))) this "getTemplateAsInputStream()")))
                            (JR/invoke this :jm_setInputStream_1 (JR/jvm-new java.io.ByteArrayInputStream (JR/invoke @l_outputStream :jm_toByteArray_0)))
                            (JR/invoke this :jm_setURIResolver_1 (BasicUriResolver/jnew_1 (JR/fget @l_transformInfoTemplateData :UNCRYPTED_EXTENSION)))
                            (JR/jreturn))))))
                    (if (== (JR/invoke @l_extension :jm_compareTo_1 (JR/fget @l_transformInfoTemplateData :ENCRYPTED_EXTENSION)) 0)
                    (do
                    (vreset! l_stringBuffer (StringMaker/jnew_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 @l_filePath)
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :EXTENSION_SEP))
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_transformInfoTemplateData :ENCRYPTED_EXTENSION))
                    (vreset! l_file (JR/scall 'AbFile :jm_createAbFile_1 (JR/to-string-of @l_stringBuffer)))
                    (if (JR/invoke @l_file :jm_isFile_0)
                        (do
                        (JR/invoke this :jm_setEncryptedTemplateFileAsInputStream_1 @l_file))))
                    (do
                    (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s "View Template File Type Is Not Recognized: ") (JR/s (JR/invoke (JR/invoke this :jm_getTransformInfoInterface_0) :jm_getTemplateFilePath_0)))))))))
                (do
                (JR/invoke this :jm_setEncryptedTemplateAsInputStream_0))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERFACTORYERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Failed to get Template Data" this "setTemplateAsInputStream()" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))
            (finally
            (JR/invoke (JR/fget this :streamUtil) :jm_close_1 @l_outputStream)
            (JR/invoke (JR/fget this :streamUtil) :jm_close_1 @l_inputStream)))
        (JR/jthrow (JR/jvm-new java.lang.Exception "Error setTemplateAsInputStream()")))))



