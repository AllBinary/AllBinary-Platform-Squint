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

(ns StoreUriResolver (:require-macros [JR]))

(JR/register 'StoreUriResolver nil '[javax.xml.transform.URIResolver])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :uriResolverStrings nil)
  (JR/fdefault this :basicURIResolver nil)
  (JR/fdefault this :parentTransformInfoInterface nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :uriResolverStrings (JR/scall 'URIResolverStrings :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_parentTransformInfoInterface p_basicURIResolver]
  (let [ l_parentTransformInfoInterface (volatile! p_parentTransformInfoInterface) l_basicURIResolver (volatile! p_basicURIResolver)]
    nil (jinitfields this)
        (JR/fset this :parentTransformInfoInterface @l_parentTransformInfoInterface)
        (JR/fset this :basicURIResolver @l_basicURIResolver))
  this)

(defn jnew_2 [p_parentTransformInfoInterface p_basicURIResolver ]
  (let [o (JR/alloc 'StoreUriResolver)] (jinit_2 o p_parentTransformInfoInterface p_basicURIResolver) o))

    
(defn jm_resolve_2 [this p_href p_base]
  (let [ l_href (volatile! p_href) l_base (volatile! p_base) l_stringBuffer (volatile! nil) l_transformInfoHttpStoreInterface (volatile! nil) l_fileAbPath (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (vreset! l_transformInfoHttpStoreInterface (JR/fget this :parentTransformInfoInterface))
            (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_stringBuffer :jm_append_1 (JR/scall 'URLGLOBALS :jm_getMainPath_0)) :jm_append_1 (JR/fget (JR/scall 'FREEBLISKET_PATH_GLOBALS :jm_getInstance_0) :XSLPATH)) :jm_append_1 (JR/invoke @l_transformInfoHttpStoreInterface :jm_getStoreName_0)) :jm_append_1 (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR)) :jm_append_1 @l_href)
            (vreset! l_fileAbPath (AbFilePath/jnew_1 (JR/to-string-of @l_stringBuffer)))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :XMLLOGGING))
                (do
                (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :uriResolverStrings) :ATTEMPT))
                (JR/invoke @l_stringBuffer :jm_append_1 @l_href)
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :uriResolverStrings) :BASE))
                (JR/invoke @l_stringBuffer :jm_append_1 @l_base)
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :uriResolverStrings) :NEW_PATH))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of @l_fileAbPath))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :uriResolverStrings) :NOTE))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'FREEBLISKET_PATH_GLOBALS :jm_getInstance_0) :XSLPATH))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :uriResolverStrings) :URL_GLOBAL))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/fget this :uriResolverStrings) :REQUIRED_EXTENSION))
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/fget this :basicURIResolver) :jm_getExtension_0))
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this (JR/fget (JR/fget this :uriResolverStrings) :RESOLVE))))
            (JR/jreturn (JR/jvm-new javax.xml.transform.stream.StreamSource (JR/invoke (CryptFileReader/jnew_2 (JR/fget (JR/scall 'TransformInfoTemplateData :jm_getInstance_0) :UNCRYPTED_EXTENSION) (JR/fget (JR/scall 'TransformInfoTemplateData :jm_getInstance_0) :ENCRYPTED_EXTENSION)) :jm_getInputStream_1 @l_fileAbPath))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je javax.xml.transform.TransformerException) (do (vreset! l_e je)
            (JR/jthrow @l_e))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jthrow (JR/jvm-new javax.xml.transform.TransformerException @l_e))) :else (throw jt))))))))
(JR/signature 'StoreUriResolver :jm_resolve_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_resolve_2)

    
(defn jm_toString_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (JR/jreturn (str (JR/s (str (JR/s (JR/scall 'URLGLOBALS :jm_getMainPath_0)) (JR/s (JR/fget (JR/scall 'FREEBLISKET_PATH_GLOBALS :jm_getInstance_0) :XSLPATH)))) (JR/s "{Store Name if Any}/{import url}"))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jreturn "StoreUriResolver - Does not work without webapp path should be changed")) :else (throw jt))))))))



