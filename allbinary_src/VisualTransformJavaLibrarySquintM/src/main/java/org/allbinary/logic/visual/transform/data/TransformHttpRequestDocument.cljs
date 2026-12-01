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
;; package org.allbinary.logic.visual.transform.data

(ns TransformHttpRequestDocument (:require-macros [JR]))

(JR/register 'TransformHttpRequestDocument nil '[TransformDocumentInterface])

(def jsv_language (atom nil))
(def jsv_local (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_language [] (JR/ensure-init jclinit-state jclinit) @jsv_language)
(defn jstatic_set_language [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_language v))
(defn jstatic_local [] (JR/ensure-init jclinit-state jclinit) @jsv_local)
(defn jstatic_set_local [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_local v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_language "en")
    (reset! jsv_local "US")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :baseNode nil)
  (JR/fdefault this :document nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_pageContext p_weblisketSession]
  (let [ l_pageContext (volatile! p_pageContext) l_weblisketSession (volatile! p_weblisketSession) l_contentType (volatile! nil) l_contentTypeNode (volatile! nil) l_languageTypeNode (volatile! nil) l_localTypeNode (volatile! nil) l_e (volatile! nil)]
    nil (jinitfields this)
        (try (do
            (vreset! l_contentType (JR/invoke (JR/scall 'AcceptableResponseGenerator :jm_getInstance_0) :jm_get_1 (JR/invoke @l_pageContext :jm_getRequest_0)))
            (JR/fset this :document (JR/scall 'DomDocumentHelper :jm_create_0))
            (vreset! l_contentTypeNode (JR/invoke (JR/fget this :document) :jm_createElement_1 @l_contentType))
            (vreset! l_languageTypeNode (JR/invoke (JR/fget this :document) :jm_createElement_1 (TransformHttpRequestDocument/jstatic_language)))
            (vreset! l_localTypeNode (JR/invoke (JR/fget this :document) :jm_createElement_1 (TransformHttpRequestDocument/jstatic_local)))
            (JR/fset this :baseNode @l_localTypeNode)
            (JR/invoke @l_languageTypeNode :jm_appendChild_1 @l_localTypeNode)
            (JR/invoke @l_contentTypeNode :jm_appendChild_1 @l_languageTypeNode)
            (JR/invoke (JR/fget this :document) :jm_appendChild_1 @l_contentTypeNode)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/invoke this :jm_log_0) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR)))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR) @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))
  this)

(defn jnew_2 [p_pageContext p_weblisketSession ]
  (let [o (JR/alloc 'TransformHttpRequestDocument)] (jinit_2 o p_pageContext p_weblisketSession) o))

    
(defn jinit_1 [this p_searchRequest]
  (let [ l_searchRequest (volatile! p_searchRequest) l_contentType (volatile! nil) l_contentTypeNode (volatile! nil) l_languageTypeNode (volatile! nil) l_localTypeNode (volatile! nil) l_e (volatile! nil)]
    nil (jinitfields this)
        (try (do
            (vreset! l_contentType (JR/invoke @l_searchRequest :jm_getContentType_0))
            (JR/fset this :document (JR/scall 'DomDocumentHelper :jm_create_0))
            (vreset! l_contentTypeNode (JR/invoke (JR/fget this :document) :jm_createElement_1 @l_contentType))
            (vreset! l_languageTypeNode (JR/invoke (JR/fget this :document) :jm_createElement_1 (TransformHttpRequestDocument/jstatic_language)))
            (vreset! l_localTypeNode (JR/invoke (JR/fget this :document) :jm_createElement_1 (TransformHttpRequestDocument/jstatic_local)))
            (JR/fset this :baseNode @l_localTypeNode)
            (JR/invoke @l_languageTypeNode :jm_appendChild_1 @l_localTypeNode)
            (JR/invoke @l_contentTypeNode :jm_appendChild_1 @l_languageTypeNode)
            (JR/invoke (JR/fget this :document) :jm_appendChild_1 @l_contentTypeNode))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR) @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))
  this)

(defn jnew_1 [p_searchRequest ]
  (let [o (JR/alloc 'TransformHttpRequestDocument)] (jinit_1 o p_searchRequest) o))

    
(defn jm_getBaseNode_0 [this]
  (let []
        (JR/fget this :baseNode)))

    
(defn jm_getDoc_0 [this]
  (let []
        (JR/fget this :document)))

    
(defn jm_log_0 [this]
  (let [ l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (if (some? (JR/fget this :baseNode))
            (do
            (JR/invoke @l_stringBuffer :jm_append_1 "BaseNode: ")
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/fget this :baseNode) :jm_getNodeName_0)))
            (do
            (JR/invoke @l_stringBuffer :jm_append_1 "Log-Error: BaseNode is Null")))
        (JR/invoke @l_stringBuffer :jm_append_1 "\nDocument: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/scall 'XmlDocumentHelper :jm_toString_1 (JR/fget this :document)))
        (JR/to-string-of @l_stringBuffer)))



