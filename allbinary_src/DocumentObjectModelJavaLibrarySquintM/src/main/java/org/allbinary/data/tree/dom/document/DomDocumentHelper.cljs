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
;; package org.allbinary.data.tree.dom.document

(ns DomDocumentHelper (:require-macros [JR]))

(JR/register 'DomDocumentHelper nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'DomDocumentHelper)] (jinit_0 o) o))

    
(defn jm_init_0 []
  (let [this nil l_commonPhoneStrings (volatile! nil) l_LIMIT (volatile! nil)]
        (vreset! l_commonPhoneStrings (JR/scall 'CommonPhoneStrings :jm_getInstance_0))
        (java.lang.System/setProperty "jdk.xml.maxElementDepth" (JR/fget @l_commonPhoneStrings :ZERO))
        (java.lang.System/setProperty "jdk.xml.xpathExprOpLimit" (JR/fget @l_commonPhoneStrings :ZERO))
        (java.lang.System/setProperty "jdk.xml.xpathTotalOpLimit" (JR/fget @l_commonPhoneStrings :ZERO))
        (vreset! l_LIMIT "500000")
        (java.lang.System/setProperty "jdk.xml.maxGeneralEntitySizeLimit" @l_LIMIT)
        (java.lang.System/setProperty "jdk.xml.totalEntitySizeLimit" @l_LIMIT)))

    
(defn jm_create_0 []
  (let [this nil l_factory (volatile! nil) l_builder (volatile! nil) l_document (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_factory (javax.xml.parsers.DocumentBuilderFactory/newInstance))
            (vreset! l_builder (JR/invoke @l_factory :jm_newDocumentBuilder_0))
            (vreset! l_document (JR/invoke @l_builder :jm_newDocument_0))
            (JR/jreturn @l_document))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jreturn nil)) :else (throw jt))))))))

    
(defn jm_create_1_oLjava_io_InputStream_ [p_inputStream]
  (let [this nil l_inputStream (volatile! p_inputStream) l_factory (volatile! nil) l_builder (volatile! nil) l_document (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_factory (javax.xml.parsers.DocumentBuilderFactory/newInstance))
            (vreset! l_builder (JR/invoke @l_factory :jm_newDocumentBuilder_0))
            (vreset! l_document (JR/invoke @l_builder :jm_parse_1 @l_inputStream))
            (JR/jreturn @l_document))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jthrow @l_e)) :else (throw jt))))))))

(declare jm_create_1_oLjava_io_InputStream_ jm_create_1_oLjava_lang_String_)
(defn jm_create_1 [& jargs]
  (JR/overload "jm_create_1" [["Ljava/io/InputStream;" jm_create_1_oLjava_io_InputStream_]["Ljava/lang/String;" jm_create_1_oLjava_lang_String_]] jargs jargs))

    
(defn jm_create_1_oLjava_lang_String_ [p_xmlString]
  (let [this nil l_xmlString (volatile! p_xmlString) l_factory (volatile! nil) l_builder (volatile! nil) l_document (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_factory (javax.xml.parsers.DocumentBuilderFactory/newInstance))
            (vreset! l_builder (JR/invoke @l_factory :jm_newDocumentBuilder_0))
            (vreset! l_document (JR/invoke @l_builder :jm_parse_1 (JR/jvm-new java.io.StringBufferInputStream @l_xmlString)))
            (JR/jreturn @l_document))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jthrow @l_e)) :else (throw jt))))))))



