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
;; package org.allbinary.data.tree.dom

;;import org.allbinary.data.tree.dom.document.DomDocumentHelper;
(ns XslHelper (:require-macros [JR]))

(JR/register 'XslHelper nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (XslHelper/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (XslHelper/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'XslHelper)] (jinit_0 o) o))

    
(defn jm_translate_3_oLjavax_xml_transform_stream_StreamSource_Ljavax_xml_transform_stream_StreamSource_Ljavax_xml_transform_stream_StreamResult_ [this p_xsltStreamSource p_xmlStreamSource p_streamResult]
  (let [ l_xsltStreamSource (volatile! p_xsltStreamSource) l_xmlStreamSource (volatile! p_xmlStreamSource) l_streamResult (volatile! p_streamResult) l_transformerFactory (volatile! nil) l_transformer (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_transformerFactory (javax.xml.transform.TransformerFactory/newInstance))
            (vreset! l_transformer (JR/invoke @l_transformerFactory :jm_newTransformer_1 @l_xsltStreamSource))
            (JR/invoke @l_transformer :jm_transform_2 @l_xmlStreamSource @l_streamResult)
            (JR/jreturn (JR/invoke @l_streamResult :jm_getOutputStream_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'XslHelper :jm_translate_3 "Ljavax/xml/transform/stream/StreamSource;Ljavax/xml/transform/stream/StreamSource;Ljavax/xml/transform/stream/StreamResult;" 'jm_translate_3_oLjavax_xml_transform_stream_StreamSource_Ljavax_xml_transform_stream_StreamSource_Ljavax_xml_transform_stream_StreamResult_)

(declare jm_translate_3_oLjavax_xml_transform_stream_StreamSource_Ljavax_xml_transform_stream_StreamSource_Ljavax_xml_transform_stream_StreamResult_ jm_translate_3_oLjavax_xml_transform_URIResolver_Ljavax_xml_transform_stream_StreamSource_Ljavax_xml_transform_stream_StreamSource_)
(defn jm_translate_3 [& jargs]
  (JR/overload "jm_translate_3" [["Ljavax/xml/transform/stream/StreamSource;Ljavax/xml/transform/stream/StreamSource;Ljavax/xml/transform/stream/StreamResult;" jm_translate_3_oLjavax_xml_transform_stream_StreamSource_Ljavax_xml_transform_stream_StreamSource_Ljavax_xml_transform_stream_StreamResult_]["Ljavax/xml/transform/URIResolver;Ljavax/xml/transform/stream/StreamSource;Ljavax/xml/transform/stream/StreamSource;" jm_translate_3_oLjavax_xml_transform_URIResolver_Ljavax_xml_transform_stream_StreamSource_Ljavax_xml_transform_stream_StreamSource_]] (rest jargs) jargs))

    
(defn jm_translate_4 [this p_resolver p_xsltStreamSource p_xmlStreamSource p_streamResult]
  (let [ l_resolver (volatile! p_resolver) l_xsltStreamSource (volatile! p_xsltStreamSource) l_xmlStreamSource (volatile! p_xmlStreamSource) l_streamResult (volatile! p_streamResult) l_tFactory (volatile! nil) l_transformer (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_tFactory (javax.xml.transform.TransformerFactory/newInstance))
            (JR/invoke @l_tFactory :jm_setURIResolver_1 @l_resolver)
            (vreset! l_transformer (JR/invoke @l_tFactory :jm_newTransformer_1 @l_xsltStreamSource))
            (JR/invoke @l_transformer :jm_transform_2 @l_xmlStreamSource @l_streamResult)
            (JR/jreturn (JR/invoke @l_streamResult :jm_getOutputStream_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'XslHelper :jm_translate_4 "Ljavax/xml/transform/URIResolver;Ljavax/xml/transform/stream/StreamSource;Ljavax/xml/transform/stream/StreamSource;Ljavax/xml/transform/stream/StreamResult;" 'jm_translate_4)

    
(defn jm_translateTemplate_2 [this p_templates p_xmlStreamSource]
  (let [ l_templates (volatile! p_templates) l_xmlStreamSource (volatile! p_xmlStreamSource) l_outputStream (volatile! nil) l_streamResult (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_outputStream (JR/jvm-new java.io.ByteArrayOutputStream))
            (vreset! l_streamResult (JR/jvm-new javax.xml.transform.stream.StreamResult @l_outputStream))
            (JR/invoke (JR/invoke @l_templates :jm_newTransformer_0) :jm_transform_2 @l_xmlStreamSource @l_streamResult)
            (JR/jreturn (JR/to-string-of (JR/invoke @l_streamResult :jm_getOutputStream_0))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'XslHelper :jm_translateTemplate_2 "Ljavax/xml/transform/Templates;Ljavax/xml/transform/stream/StreamSource;" 'jm_translateTemplate_2)

    
(defn jm_translate_2_oLjavax_xml_transform_stream_StreamSource_Lorg_w3c_dom_Document_ [this p_xsltStreamSource p_xmlDocument]
  (let [ l_xsltStreamSource (volatile! p_xsltStreamSource) l_xmlDocument (volatile! p_xmlDocument) l_outputStream (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_outputStream (JR/jvm-new java.io.ByteArrayOutputStream))
            (JR/jreturn (JR/to-string-of (JR/invoke this :jm_translate_3 @l_xsltStreamSource (JR/jvm-new javax.xml.transform.stream.StreamSource (JR/jvm-new java.io.StringBufferInputStream (JR/scall 'XmlDocumentHelper :jm_toString_1 @l_xmlDocument))) (JR/jvm-new javax.xml.transform.stream.StreamResult @l_outputStream)))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'XslHelper :jm_translate_2 "Ljavax/xml/transform/stream/StreamSource;Lorg/w3c/dom/Document;" 'jm_translate_2_oLjavax_xml_transform_stream_StreamSource_Lorg_w3c_dom_Document_)

(declare jm_translate_2_oLjavax_xml_transform_stream_StreamSource_Lorg_w3c_dom_Document_ jm_translate_2_oLjavax_xml_transform_stream_StreamSource_Ljavax_xml_transform_stream_StreamSource_)
(defn jm_translate_2 [& jargs]
  (JR/overload "jm_translate_2" [["Ljavax/xml/transform/stream/StreamSource;Lorg/w3c/dom/Document;" jm_translate_2_oLjavax_xml_transform_stream_StreamSource_Lorg_w3c_dom_Document_]["Ljavax/xml/transform/stream/StreamSource;Ljavax/xml/transform/stream/StreamSource;" jm_translate_2_oLjavax_xml_transform_stream_StreamSource_Ljavax_xml_transform_stream_StreamSource_]] (rest jargs) jargs))

    
(defn jm_translate_2_oLjavax_xml_transform_stream_StreamSource_Ljavax_xml_transform_stream_StreamSource_ [this p_xsltStreamSource p_xmlStreamSource]
  (let [ l_xsltStreamSource (volatile! p_xsltStreamSource) l_xmlStreamSource (volatile! p_xmlStreamSource) l_outputStream (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_outputStream (JR/jvm-new java.io.ByteArrayOutputStream))
            (JR/jreturn (JR/to-string-of (JR/invoke this :jm_translate_3 @l_xsltStreamSource @l_xmlStreamSource (JR/jvm-new javax.xml.transform.stream.StreamResult @l_outputStream)))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'XslHelper :jm_translate_2 "Ljavax/xml/transform/stream/StreamSource;Ljavax/xml/transform/stream/StreamSource;" 'jm_translate_2_oLjavax_xml_transform_stream_StreamSource_Ljavax_xml_transform_stream_StreamSource_)

    
(defn jm_translate_3_oLjavax_xml_transform_URIResolver_Ljavax_xml_transform_stream_StreamSource_Ljavax_xml_transform_stream_StreamSource_ [this p_resolver p_xsltStreamSource p_xmlStreamSource]
  (let [ l_resolver (volatile! p_resolver) l_xsltStreamSource (volatile! p_xsltStreamSource) l_xmlStreamSource (volatile! p_xmlStreamSource) l_outputStream (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_outputStream (JR/jvm-new java.io.ByteArrayOutputStream))
            (JR/jreturn (JR/to-string-of (JR/invoke this :jm_translate_4 @l_resolver @l_xsltStreamSource @l_xmlStreamSource (JR/jvm-new javax.xml.transform.stream.StreamResult @l_outputStream)))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'XslHelper :jm_translate_3 "Ljavax/xml/transform/URIResolver;Ljavax/xml/transform/stream/StreamSource;Ljavax/xml/transform/stream/StreamSource;" 'jm_translate_3_oLjavax_xml_transform_URIResolver_Ljavax_xml_transform_stream_StreamSource_Ljavax_xml_transform_stream_StreamSource_)

    
(defn jm_export_3 [this p_outputFile p_xsltFilePath p_xmlDocument]
  (let [ l_outputFile (volatile! p_outputFile) l_xsltFilePath (volatile! p_xsltFilePath) l_xmlDocument (volatile! p_xmlDocument) l_e (volatile! nil)]
        (try (do
            (JR/invoke @l_outputFile :jm_createNewFile_0)
            (JR/invoke this :jm_translate_3 (JR/jvm-new javax.xml.transform.stream.StreamSource @l_xsltFilePath) (JR/jvm-new javax.xml.transform.stream.StreamSource (JR/jvm-new java.io.StringBufferInputStream (JR/scall 'XmlDocumentHelper :jm_toString_1 @l_xmlDocument))) (JR/jvm-new javax.xml.transform.stream.StreamResult @l_outputFile)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jthrow @l_e)) :else (throw jt)))))))
(JR/signature 'XslHelper :jm_export_3 "Ljava/io/File;Ljava/lang/String;Lorg/w3c/dom/Document;" 'jm_export_3)



