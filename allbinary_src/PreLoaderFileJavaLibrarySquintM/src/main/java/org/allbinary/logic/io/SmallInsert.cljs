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
;; package org.allbinary.logic.io

(ns SmallInsert (:require-macros [JR]))

(JR/register 'SmallInsert nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :fileName nil)
  (JR/fdefault this :string nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_fileName]
  (let [ l_fileName (volatile! p_fileName)]
    nil (jinitfields this)
        (JR/fset this :fileName @l_fileName)
        (JR/fset this :string (JR/invoke (JR/scall 'AbFileSystem :jm_getInstance_0) :jm_readAsString_1 @l_fileName)))
  this)

(defn jnew_1 [p_fileName ]
  (let [o (JR/alloc 'SmallInsert)] (jinit_1 o p_fileName) o))

    
(defn jm_atBeginning_1 [this p_text]
  (let [ l_text (volatile! p_text) l_idFile (volatile! nil) l_idOutData (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_idFile (JR/jvm-new java.io.FileOutputStream (JR/fget this :fileName)))
            (vreset! l_idOutData (JR/jvm-new java.io.DataOutputStream @l_idFile))
            (JR/invoke @l_idOutData :jm_writeBytes_1 (str (JR/s @l_text) (JR/s (JR/fget this :string))))
            (JR/jreturn true))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :IDLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "insertAtBeginning" @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))
(JR/signature 'SmallInsert :jm_atBeginning_1 "Ljava/lang/String;" 'jm_atBeginning_1)

    
(defn jm_after_2 [this p_text p_after]
  (let [ l_text (volatile! p_text) l_after (volatile! p_after) l_index (volatile! nil) l_start (volatile! nil) l_end (volatile! nil) l_idFile (volatile! nil) l_idOutData (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_index (JR/invoke (JR/fget this :string) :jm_indexOf_1 @l_after))
            (if (< @l_index 0)
                (do
                (JR/println* (str (JR/s (str (JR/s (str (JR/s "No such start: ") (JR/s @l_after))) (JR/s " in: "))) (JR/s (JR/fget this :string))))
                (JR/jreturn false)))
            (vreset! l_index (int (JR/unchecked-add @l_index (JR/slength @l_after))))
            (vreset! l_start (JR/invoke (JR/fget this :string) :jm_substring_2 0 @l_index))
            (vreset! l_end (JR/invoke (JR/fget this :string) :jm_substring_2 (int (JR/unchecked-add @l_index 1)) (JR/slength (JR/fget this :string))))
            (vreset! l_idFile (JR/jvm-new java.io.FileOutputStream (JR/fget this :fileName)))
            (vreset! l_idOutData (JR/jvm-new java.io.DataOutputStream @l_idFile))
            (JR/invoke @l_idOutData :jm_writeBytes_1 (str (JR/s (str (JR/s @l_start) (JR/s @l_text))) (JR/s @l_end)))
            (JR/invoke @l_idOutData :jm_close_0)
            (JR/invoke @l_idFile :jm_close_0)
            (JR/jreturn true))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :IDLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "after" @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))
(JR/signature 'SmallInsert :jm_after_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_after_2)

    
(defn jm_atEnd_1 [this p_text]
  (let [ l_text (volatile! p_text) l_idFile (volatile! nil) l_idOutData (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_idFile (JR/jvm-new java.io.FileOutputStream (JR/fget this :fileName)))
            (vreset! l_idOutData (JR/jvm-new java.io.DataOutputStream @l_idFile))
            (JR/invoke @l_idOutData :jm_writeBytes_1 (str (JR/s (JR/fget this :string)) (JR/s @l_text)))
            (JR/jreturn true))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :IDLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "insertAtEnd" @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))
(JR/signature 'SmallInsert :jm_atEnd_1 "Ljava/lang/String;" 'jm_atEnd_1)



