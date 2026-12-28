;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2022 AllBinary 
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

(ns XmlDocumentHelper (:require-macros [JR]))

(JR/register 'XmlDocumentHelper nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (XmlDocumentHelper/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lockObject nil)
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :INDENT_NUMBER nil)
  (JR/fdefault this :indent 0)
  (JR/fdefault this :ignoreDeclaration false)
    (JR/fset this :lockObject (JR/jvm-new java.lang.Object))
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :INDENT_NUMBER "indent-number")
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (XmlDocumentHelper/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (JR/invoke this :jm_init_2 4 true))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'XmlDocumentHelper)] (jinit_0 o) o))

    
(defn jm_init_2 [this p_indent p_ignoreDeclaration]
  (let [ l_indent p_indent l_ignoreDeclaration p_ignoreDeclaration]
        (JR/locking (JR/fget this :lockObject)
            (JR/fset this :indent l_indent)
            (JR/fset this :ignoreDeclaration l_ignoreDeclaration))))
(JR/signature 'XmlDocumentHelper :jm_init_2 "IZ" 'jm_init_2)

    
(defn jm_createTransformer_2 [this p_indent p_ignoreDeclaration]
  (let [ l_indent p_indent l_ignoreDeclaration p_ignoreDeclaration l_booleanFactory (volatile! nil) l_transformerFactory (volatile! nil) l_e (volatile! nil) l_transformer (volatile! nil)]
        (vreset! l_booleanFactory (JR/scall 'BooleanFactory :jm_getInstance_0))
        (vreset! l_transformerFactory (JR/invoke (JR/scall 'XslHelper :jm_getInstance_0) :jm_newTransformerFactory_0))
        (try (do
            (JR/invoke @l_transformerFactory :jm_setAttribute_2 (JR/fget this :INDENT_NUMBER) l_indent))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.IllegalArgumentException) (do (vreset! l_e je)
            nil) :else (throw jt)))))
        (vreset! l_transformer (JR/invoke @l_transformerFactory :jm_newTransformer_0))
        (JR/invoke @l_transformer :jm_setOutputProperty_2 javax.xml.transform.OutputKeys/ENCODING (JR/fget (JR/scall 'CharacterSetData :jm_getInstance_0) :UTF_8))
        (JR/invoke @l_transformer :jm_setOutputProperty_2 javax.xml.transform.OutputKeys/OMIT_XML_DECLARATION (if l_ignoreDeclaration (JR/fget @l_booleanFactory :YES) (JR/fget @l_booleanFactory :NO)))
        (JR/invoke @l_transformer :jm_setOutputProperty_2 javax.xml.transform.OutputKeys/INDENT (JR/fget @l_booleanFactory :YES))
        @l_transformer))
(JR/signature 'XmlDocumentHelper :jm_createTransformer_2 "IZ" 'jm_createTransformer_2)

    
(defn jm_createTransformer_0 [this]
  (let [ l_currentIndent (volatile! nil) l_currentIgnoreDeclaration (volatile! nil)]
        (vreset! l_currentIndent 0)
        (vreset! l_currentIgnoreDeclaration false)
        (JR/locking (JR/fget this :lockObject)
            (vreset! l_currentIndent (JR/fget this :indent))
            (vreset! l_currentIgnoreDeclaration (JR/fget this :ignoreDeclaration)))
        (XmlDocumentHelper/jm_createTransformer_2 this @l_currentIndent @l_currentIgnoreDeclaration)))

    
(defn jm_format_1 [this p_xmlString]
  (let [ l_xmlString p_xmlString]
        (JR/invoke this :jm_formatWithTransformer_2 l_xmlString (JR/invoke this :jm_createTransformer_0))))
(JR/signature 'XmlDocumentHelper :jm_format_1 "Ljava/lang/String;" 'jm_format_1)

    
(defn jm_formatWithTransformer_2 [this p_xmlString p_transformer]
  (let [ l_xmlString p_xmlString l_transformer p_transformer l_src (volatile! nil) l_document (volatile! nil) l_out (volatile! nil)]
        (vreset! l_src (InputSource/jnew_1 (JR/jvm-new java.io.StringReader l_xmlString)))
        (vreset! l_document (JR/invoke (JR/invoke (javax.xml.parsers.DocumentBuilderFactory/newInstance) :jm_newDocumentBuilder_0) :jm_parse_1 @l_src))
        (vreset! l_out (JR/jvm-new java.io.StringWriter))
        (JR/invoke l_transformer :jm_transform_2 (JR/jvm-new javax.xml.transform.dom.DOMSource @l_document) (JR/jvm-new javax.xml.transform.stream.StreamResult @l_out))
        (JR/to-string-of @l_out)))
(JR/signature 'XmlDocumentHelper :jm_formatWithTransformer_2 "Ljava/lang/String;Ljavax/xml/transform/Transformer;" 'jm_formatWithTransformer_2)

    
(defn jm_toString_1 [p_document]
  (let [this nil l_document p_document l_domSource (volatile! nil) l_byteArrayOutputStream (volatile! nil) l_streamResult (volatile! nil) l_copyTransformerFactory (volatile! nil) l_copyTransformer (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_domSource (JR/jvm-new javax.xml.transform.dom.DOMSource l_document))
            (vreset! l_byteArrayOutputStream (JR/jvm-new java.io.ByteArrayOutputStream))
            (vreset! l_streamResult (JR/jvm-new javax.xml.transform.stream.StreamResult @l_byteArrayOutputStream))
            (vreset! l_copyTransformerFactory (JR/invoke (JR/scall 'XslHelper :jm_getInstance_0) :jm_newTransformerFactory_0))
            (vreset! l_copyTransformer (JR/invoke @l_copyTransformerFactory :jm_newTransformer_0))
            (JR/invoke @l_copyTransformer :jm_transform_2 @l_domSource @l_streamResult)
            (JR/jreturn (JR/to-string-of @l_byteArrayOutputStream)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jthrow @l_e)) :else (throw jt))))))))



