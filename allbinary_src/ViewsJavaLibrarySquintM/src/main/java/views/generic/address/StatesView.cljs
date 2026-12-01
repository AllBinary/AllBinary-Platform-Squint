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
;; package views.generic.address

(ns StatesView (:require-macros [JR]))

(JR/register 'StatesView nil '[DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'StatesView)] (jinit_0 o) o))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_node (volatile! nil) l_statesFile (volatile! nil) l_lineReader (volatile! nil) l_option (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_node (JR/invoke @l_document :jm_createElement_1 (JR/sget 'StreetAddressData "STATES")))
            (vreset! l_statesFile (str (JR/s (str (JR/s (JR/scall 'URLGLOBALS :jm_getMainPath_0)) (JR/s (JR/fget (JR/scall 'FREEBLISKET_PATH_GLOBALS :jm_getInstance_0) :LINEDATAPATH)))) (JR/s "states.txt")))
            (vreset! l_lineReader (LineReader/jnew_1 @l_statesFile))
            (JR/jwhile false false (JR/invoke @l_lineReader :jm_hasNext_0)
                (vreset! l_option (JR/invoke @l_lineReader :jm_next_0))
                (JR/invoke @l_node :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/sget 'StreetAddressData "STATE") @l_option)))
            (JR/jreturn @l_node))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this "toXmlNode" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'StatesView :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)



