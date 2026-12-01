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

(ns AbTransformer (:require-macros [JR]))

(JR/register 'AbTransformer nil '[BasicTransformerInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :transformInfoInterface nil)
  (JR/fdefault this :inputStream nil)
  (JR/fdefault this :uriResolver nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_transformInfoInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface)]
    nil (jinitfields this)
        (JR/fset this :transformInfoInterface @l_transformInfoInterface))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'AbTransformer)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jm_getTransformInfoInterface_0 [this]
  (let []
        (JR/fget this :transformInfoInterface)))

    
(defn jm_setInputStream_1 [this p_inputStream]
  (let [ l_inputStream (volatile! p_inputStream)]
        (JR/fset this :inputStream @l_inputStream)))
(JR/signature 'AbTransformer :jm_setInputStream_1 "Ljava/io/InputStream;" 'jm_setInputStream_1)

    
(defn jm_setURIResolver_1 [this p_uriResolver]
  (let [ l_uriResolver (volatile! p_uriResolver)]
        (JR/fset this :uriResolver @l_uriResolver)))
(JR/signature 'AbTransformer :jm_setURIResolver_1 "Ljavax/xml/transform/URIResolver;" 'jm_setURIResolver_1)

    
(defn jm_getInputStream_0 [this]
  (let []
        (JR/fget this :inputStream)))

    
(defn jm_getURIResolver_0 [this]
  (let []
        (JR/fget this :uriResolver)))

    
(defn jm_getStreamSource_0 [this]
  (let []
        (JR/jvm-new javax.xml.transform.stream.StreamSource (JR/invoke this :jm_getInputStream_0))))

    
(defn jm_translate_1 [this p_xmlDocumentStr]
  (let [ l_xmlDocumentStr (volatile! p_xmlDocumentStr) l_result (volatile! nil) l_transformInfoObjectConfigGeneratorInterface (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :XMLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "xml: \n") (JR/s @l_xmlDocumentStr)) this "translate(String xmlDocumentStr)")))
            (if (nil? (JR/invoke this :jm_getURIResolver_0))
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception "No URIResolver"))))
            (vreset! l_result (JR/invoke (JR/scall 'XslHelper :jm_getInstance_0) :jm_translate_3 (JR/invoke this :jm_getURIResolver_0) (JR/jvm-new javax.xml.transform.stream.StreamSource (JR/invoke this :jm_getInputStream_0)) (JR/jvm-new javax.xml.transform.stream.StreamSource (JR/jvm-new java.io.StringBufferInputStream @l_xmlDocumentStr))))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :XSLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "translated xml: ") (JR/s @l_result)) this "translate(String xmlDocumentStr)")))
            (vreset! l_transformInfoObjectConfigGeneratorInterface (JR/invoke (JR/scall 'TransformInfoObjectConfigGeneratorFactory :jm_getInstance_0) :jm_getInstance_1 (JR/invoke this :jm_getTransformInfoInterface_0)))
            (JR/jreturn (JR/invoke @l_transformInfoObjectConfigGeneratorInterface :jm_process_1 @l_result)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/invoke (JR/fget this :transformInfoInterface) :jm_log_0) this "translate(document)" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))
(JR/signature 'AbTransformer :jm_translate_1 "Ljava/lang/String;" 'jm_translate_1)



