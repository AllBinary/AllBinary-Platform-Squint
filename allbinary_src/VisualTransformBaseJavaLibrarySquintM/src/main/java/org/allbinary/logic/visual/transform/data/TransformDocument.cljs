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

(ns TransformDocument (:require-macros [JR]))

(JR/register 'TransformDocument nil '[TransformDocumentInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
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

    
(defn jinit_0 [this]
  (let [ l_allbinaryNode (volatile! nil) l_e (volatile! nil)]
    nil (jinitfields this)
        (try (do
            (JR/fset this :document (JR/scall 'DomDocumentHelper :jm_create_0))
            (vreset! l_allbinaryNode (JR/invoke (JR/fget this :document) :jm_createElement_1 "allbinary"))
            (JR/fset this :baseNode @l_allbinaryNode)
            (JR/invoke (JR/fget this :document) :jm_appendChild_1 (JR/fget this :baseNode))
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

(defn jnew_0 []
  (let [o (JR/alloc 'TransformDocument)] (jinit_0 o) o))

    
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



