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
  (JR/fdefault this :processor nil)
    (JR/fset this :processor (XslHelper_Processor/jstatic_JAXP))
  this)

    
(defn jm_getProcessor_0 [this]
  (let []
        (JR/fget this :processor)))

    
(defn jm_setProcessor_1 [this p_processor]
  (let [ l_processor p_processor]
        (JR/fset this :processor (java.util.Objects/requireNonNull l_processor))))
(JR/signature 'XslHelper :jm_setProcessor_1 "Lorg/allbinary/data/tree/dom/XslHelper$Processor;" 'jm_setProcessor_1)

    
(defn jm_newTransformerFactory_0 [this]
  (let []
        (JR/invoke (JR/fget this :processor) :jm_newTransformerFactory_0)))

    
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
  (let [ l_xsltStreamSource p_xsltStreamSource l_xmlStreamSource p_xmlStreamSource l_streamResult p_streamResult l_transformerFactory (volatile! nil) l_transformer (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_transformerFactory (JR/invoke this :jm_newTransformerFactory_0))
            (vreset! l_transformer (JR/invoke @l_transformerFactory :jm_newTransformer_1 l_xsltStreamSource))
            (JR/invoke @l_transformer :jm_transform_2 l_xmlStreamSource l_streamResult)
            (JR/jreturn (JR/invoke l_streamResult :jm_getOutputStream_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'XslHelper :jm_translate_3 "Ljavax/xml/transform/stream/StreamSource;Ljavax/xml/transform/stream/StreamSource;Ljavax/xml/transform/stream/StreamResult;" 'jm_translate_3_oLjavax_xml_transform_stream_StreamSource_Ljavax_xml_transform_stream_StreamSource_Ljavax_xml_transform_stream_StreamResult_)

(declare jm_translate_3_oLjavax_xml_transform_stream_StreamSource_Ljavax_xml_transform_stream_StreamSource_Ljavax_xml_transform_stream_StreamResult_ jm_translate_3_oLjavax_xml_transform_URIResolver_Ljavax_xml_transform_stream_StreamSource_Ljavax_xml_transform_stream_StreamSource_)
(defn jm_translate_3 [& jargs]
  (JR/overload "jm_translate_3" [["Ljavax/xml/transform/stream/StreamSource;Ljavax/xml/transform/stream/StreamSource;Ljavax/xml/transform/stream/StreamResult;" jm_translate_3_oLjavax_xml_transform_stream_StreamSource_Ljavax_xml_transform_stream_StreamSource_Ljavax_xml_transform_stream_StreamResult_]["Ljavax/xml/transform/URIResolver;Ljavax/xml/transform/stream/StreamSource;Ljavax/xml/transform/stream/StreamSource;" jm_translate_3_oLjavax_xml_transform_URIResolver_Ljavax_xml_transform_stream_StreamSource_Ljavax_xml_transform_stream_StreamSource_]] (rest jargs) jargs))

    
(defn jm_translate_4 [this p_resolver p_xsltStreamSource p_xmlStreamSource p_streamResult]
  (let [ l_resolver p_resolver l_xsltStreamSource p_xsltStreamSource l_xmlStreamSource p_xmlStreamSource l_streamResult p_streamResult l_tFactory (volatile! nil) l_transformer (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_tFactory (JR/invoke this :jm_newTransformerFactory_0))
            (JR/invoke @l_tFactory :jm_setURIResolver_1 l_resolver)
            (vreset! l_transformer (JR/invoke @l_tFactory :jm_newTransformer_1 l_xsltStreamSource))
            (JR/invoke @l_transformer :jm_transform_2 l_xmlStreamSource l_streamResult)
            (JR/jreturn (JR/invoke l_streamResult :jm_getOutputStream_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'XslHelper :jm_translate_4 "Ljavax/xml/transform/URIResolver;Ljavax/xml/transform/stream/StreamSource;Ljavax/xml/transform/stream/StreamSource;Ljavax/xml/transform/stream/StreamResult;" 'jm_translate_4)

    
(defn jm_translateTemplate_2 [this p_templates p_xmlStreamSource]
  (let [ l_templates p_templates l_xmlStreamSource p_xmlStreamSource l_outputStream (volatile! nil) l_streamResult (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_outputStream (JR/jvm-new java.io.ByteArrayOutputStream))
            (vreset! l_streamResult (JR/jvm-new javax.xml.transform.stream.StreamResult @l_outputStream))
            (JR/invoke (JR/invoke l_templates :jm_newTransformer_0) :jm_transform_2 l_xmlStreamSource @l_streamResult)
            (JR/jreturn (JR/to-string-of (JR/invoke @l_streamResult :jm_getOutputStream_0))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'XslHelper :jm_translateTemplate_2 "Ljavax/xml/transform/Templates;Ljavax/xml/transform/stream/StreamSource;" 'jm_translateTemplate_2)

    
(defn jm_translate_2_oLjavax_xml_transform_stream_StreamSource_Lorg_w3c_dom_Document_ [this p_xsltStreamSource p_xmlDocument]
  (let [ l_xsltStreamSource p_xsltStreamSource l_xmlDocument p_xmlDocument l_outputStream (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_outputStream (JR/jvm-new java.io.ByteArrayOutputStream))
            (JR/jreturn (JR/to-string-of (JR/invoke this :jm_translate_3 l_xsltStreamSource (JR/jvm-new javax.xml.transform.stream.StreamSource (JR/jvm-new java.io.StringBufferInputStream (JR/scall 'XmlDocumentHelper :jm_toString_1 l_xmlDocument))) (JR/jvm-new javax.xml.transform.stream.StreamResult @l_outputStream)))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'XslHelper :jm_translate_2 "Ljavax/xml/transform/stream/StreamSource;Lorg/w3c/dom/Document;" 'jm_translate_2_oLjavax_xml_transform_stream_StreamSource_Lorg_w3c_dom_Document_)

(declare jm_translate_2_oLjavax_xml_transform_stream_StreamSource_Lorg_w3c_dom_Document_ jm_translate_2_oLjavax_xml_transform_stream_StreamSource_Ljavax_xml_transform_stream_StreamSource_)
(defn jm_translate_2 [& jargs]
  (JR/overload "jm_translate_2" [["Ljavax/xml/transform/stream/StreamSource;Lorg/w3c/dom/Document;" jm_translate_2_oLjavax_xml_transform_stream_StreamSource_Lorg_w3c_dom_Document_]["Ljavax/xml/transform/stream/StreamSource;Ljavax/xml/transform/stream/StreamSource;" jm_translate_2_oLjavax_xml_transform_stream_StreamSource_Ljavax_xml_transform_stream_StreamSource_]] (rest jargs) jargs))

    
(defn jm_translate_2_oLjavax_xml_transform_stream_StreamSource_Ljavax_xml_transform_stream_StreamSource_ [this p_xsltStreamSource p_xmlStreamSource]
  (let [ l_xsltStreamSource p_xsltStreamSource l_xmlStreamSource p_xmlStreamSource l_outputStream (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_outputStream (JR/jvm-new java.io.ByteArrayOutputStream))
            (JR/jreturn (JR/to-string-of (JR/invoke this :jm_translate_3 l_xsltStreamSource l_xmlStreamSource (JR/jvm-new javax.xml.transform.stream.StreamResult @l_outputStream)))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'XslHelper :jm_translate_2 "Ljavax/xml/transform/stream/StreamSource;Ljavax/xml/transform/stream/StreamSource;" 'jm_translate_2_oLjavax_xml_transform_stream_StreamSource_Ljavax_xml_transform_stream_StreamSource_)

    
(defn jm_translate_3_oLjavax_xml_transform_URIResolver_Ljavax_xml_transform_stream_StreamSource_Ljavax_xml_transform_stream_StreamSource_ [this p_resolver p_xsltStreamSource p_xmlStreamSource]
  (let [ l_resolver p_resolver l_xsltStreamSource p_xsltStreamSource l_xmlStreamSource p_xmlStreamSource l_outputStream (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_outputStream (JR/jvm-new java.io.ByteArrayOutputStream))
            (JR/jreturn (JR/to-string-of (JR/invoke this :jm_translate_4 l_resolver l_xsltStreamSource l_xmlStreamSource (JR/jvm-new javax.xml.transform.stream.StreamResult @l_outputStream)))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'XslHelper :jm_translate_3 "Ljavax/xml/transform/URIResolver;Ljavax/xml/transform/stream/StreamSource;Ljavax/xml/transform/stream/StreamSource;" 'jm_translate_3_oLjavax_xml_transform_URIResolver_Ljavax_xml_transform_stream_StreamSource_Ljavax_xml_transform_stream_StreamSource_)

    
(defn jm_export_3 [this p_outputFile p_xsltFilePath p_xmlDocument]
  (let [ l_outputFile p_outputFile l_xsltFilePath p_xsltFilePath l_xmlDocument p_xmlDocument l_e (volatile! nil)]
        (try (do
            (JR/invoke l_outputFile :jm_createNewFile_0)
            (JR/invoke this :jm_translate_3 (JR/jvm-new javax.xml.transform.stream.StreamSource l_xsltFilePath) (JR/jvm-new javax.xml.transform.stream.StreamSource (JR/jvm-new java.io.StringBufferInputStream (JR/scall 'XmlDocumentHelper :jm_toString_1 l_xmlDocument))) (JR/jvm-new javax.xml.transform.stream.StreamResult l_outputFile)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jthrow @l_e)) :else (throw jt)))))))
(JR/signature 'XslHelper :jm_export_3 "Ljava/io/File;Ljava/lang/String;Lorg/w3c/dom/Document;" 'jm_export_3)


(ns XslHelper_Processor (:require-macros [JR]))

(JR/register 'XslHelper_Processor nil '[])

(def jsv_QUIXSLT_FACTORY_PROPERTY (atom nil))
(def jsv_GAE (atom nil))
(def jsv_JAXP (atom nil))
(def jsv_JDK_XSLTC (atom nil))
(def jsv_SAXON (atom nil))
(def jsv_XALAN (atom nil))
(def jsv_QUIXSLT (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_QUIXSLT_FACTORY_PROPERTY [] (JR/ensure-init jclinit-state jclinit) @jsv_QUIXSLT_FACTORY_PROPERTY)
(defn jstatic_set_QUIXSLT_FACTORY_PROPERTY [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_QUIXSLT_FACTORY_PROPERTY v))
(defn jstatic_GAE [] (JR/ensure-init jclinit-state jclinit) @jsv_GAE)
(defn jstatic_set_GAE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_GAE v))
(defn jstatic_JAXP [] (JR/ensure-init jclinit-state jclinit) @jsv_JAXP)
(defn jstatic_set_JAXP [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_JAXP v))
(defn jstatic_JDK_XSLTC [] (JR/ensure-init jclinit-state jclinit) @jsv_JDK_XSLTC)
(defn jstatic_set_JDK_XSLTC [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_JDK_XSLTC v))
(defn jstatic_SAXON [] (JR/ensure-init jclinit-state jclinit) @jsv_SAXON)
(defn jstatic_set_SAXON [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SAXON v))
(defn jstatic_XALAN [] (JR/ensure-init jclinit-state jclinit) @jsv_XALAN)
(defn jstatic_set_XALAN [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_XALAN v))
(defn jstatic_QUIXSLT [] (JR/ensure-init jclinit-state jclinit) @jsv_QUIXSLT)
(defn jstatic_set_QUIXSLT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_QUIXSLT v))

(defn jclinit_p1 []
  (let [this nil]
        (reset! jsv_QUIXSLT_FACTORY_PROPERTY "allbinary.xslt.quixslt.factory")
        (reset! jsv_GAE (XslHelper_Processor/jm_named_2 "GAE" "org.apache.xalan.processor.TransformerFactoryImpl"))
        (reset! jsv_JAXP (XslHelper_Processor/jnew_2 "JAXP" nil))
        (reset! jsv_JDK_XSLTC (XslHelper_Processor/jm_named_2 "JDK_XSLTC" "com.sun.org.apache.xalan.internal.xsltc.trax.TransformerFactoryImpl"))
        (reset! jsv_SAXON (XslHelper_Processor/jm_named_2 "SAXON" "net.sf.saxon.TransformerFactoryImpl"))
        (reset! jsv_XALAN (XslHelper_Processor/jm_named_2 "XALAN" "org.apache.xalan.xsltc.trax.TransformerFactoryImpl"))
        (reset! jsv_QUIXSLT (XslHelper_Processor/jnew_2 "QUIXSLT" nil))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :name nil)
  (JR/fdefault this :factory nil)
  this)

        
(defn jinit_2 [this p_name p_factory]
  (let [ l_name p_name l_factory p_factory]
    nil (jinitfields this)
            (JR/fset this :name l_name)
            (JR/fset this :factory l_factory))
  this)

(defn jnew_2 [p_name p_factory ]
  (let [o (JR/alloc 'XslHelper_Processor)] (jinit_2 o p_name p_factory) o))

        
(defn jm_named_2 [p_name p_factoryClass]
  (let [this nil l_name p_name l_factoryClass p_factoryClass]
            (XslHelper_Processor/jnew_2 l_name nil)))

        
(defn jm_loadFactory_1 [p_factoryClass]
  (let [this nil l_factoryClass p_factoryClass]
            (javax.xml.transform.TransformerFactory/newInstance l_factoryClass (JR/invoke (java.lang.Thread/currentThread) :jm_getContextClassLoader_0))))

        
(defn jm_newQuiXsltFactory_0 []
  (let [this nil l_factoryClass (volatile! nil)]
            (vreset! l_factoryClass (JR/invoke (java.lang.System/getProperty (XslHelper_Processor/jstatic_QUIXSLT_FACTORY_PROPERTY) "") :jm_trim_0))
            (if (JR/invoke @l_factoryClass :jm_isEmpty_0)
                (do
                (JR/jthrow (JR/jvm-new javax.xml.transform.TransformerFactoryConfigurationError (str (JR/s (str (JR/s "QuiXSLT requires a JAXP adapter on the classpath. Set ") (JR/s (XslHelper_Processor/jstatic_QUIXSLT_FACTORY_PROPERTY)))) (JR/s " to its TransformerFactory class name."))))))
            (XslHelper_Processor/jm_loadFactory_1 @l_factoryClass)))

        
(defn jm_newTransformerFactory_0 [this]
  (let []
            (JR/invoke (JR/fget this :factory) :jm_get_0)))

        
(defn jm_toString_0 [this]
  (let []
            (JR/fget this :name)))


;; Caches a single stylesheet and recompiles it when the selected processor changes. 
(ns XslHelper_TemplatesCache (:require-macros [JR]))

(JR/register 'XslHelper_TemplatesCache nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lockObject nil)
  (JR/fdefault this :resolver nil)
  (JR/fdefault this :processor nil)
  (JR/fdefault this :templates nil)
        (JR/fset this :lockObject (JR/jvm-new java.lang.Object))
  this)

        
(defn jinit_1 [this p_resolver]
  (let [ l_resolver p_resolver]
    nil (jinitfields this)
            (JR/fset this :resolver l_resolver))
  this)

(defn jnew_1 [p_resolver ]
  (let [o (JR/alloc 'XslHelper_TemplatesCache)] (jinit_1 o p_resolver) o))

        
(defn jm_get_1 [this p_stylesheet]
  (let [ l_stylesheet p_stylesheet l_selected (volatile! nil) l_factory (volatile! nil)](JR/method
            (JR/locking (JR/fget this :lockObject)
                (vreset! l_selected (JR/invoke (XslHelper/jm_getInstance_0) :jm_getProcessor_0))
                (if (or (nil? (JR/fget this :templates)) (not (JR/eq (JR/fget this :processor) @l_selected)))
                    (do
                    (vreset! l_factory (JR/invoke @l_selected :jm_newTransformerFactory_0))
                    (JR/invoke @l_factory :jm_setURIResolver_1 (JR/fget this :resolver))
                    (JR/fset this :templates (JR/invoke @l_factory :jm_newTemplates_1 (JR/invoke l_stylesheet :jm_call_0)))
                    (JR/fset this :processor @l_selected)))
                (JR/jreturn (JR/fget this :templates))))))
(JR/signature 'XslHelper_TemplatesCache :jm_get_1 "Ljava/util/concurrent/Callable;" 'jm_get_1)



