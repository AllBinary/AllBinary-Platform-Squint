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
;; package org.allbinary.business.user.quoterequest

(ns QuoteRequest (:require-macros [JR]))

(JR/register 'QuoteRequest nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :id nil)
  (JR/fdefault this :userName nil)
  (JR/fdefault this :projectInfo nil)
  (JR/fdefault this :userComments nil)
  (JR/fdefault this :budget nil)
  (JR/fdefault this :timeFrame nil)
  (JR/fdefault this :comments nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_userName p_request]
  (let [ l_userName (volatile! p_userName) l_request (volatile! p_request) l_quoteRequestData (volatile! nil)]
    nil (jinitfields this)
        (vreset! l_quoteRequestData (JR/scall 'QuoteRequestData :jm_getInstance_0))
        (JR/fset this :id (JR/invoke (QuoteRequestIdGenerator/jnew_0) :jm_getNext_0))
        (JR/invoke this :jm_setUserName_1 @l_userName)
        (JR/invoke this :jm_setProjectInfo_1 (JR/invoke @l_request :jm_getParameter_1 (JR/fget @l_quoteRequestData :PROJECT_INFO)))
        (JR/invoke this :jm_setUserComments_1 (JR/invoke @l_request :jm_getParameter_1 (JR/fget @l_quoteRequestData :CUSTOMER_COMMENTS)))
        (JR/invoke this :jm_setBudget_1 (JR/invoke @l_request :jm_getParameter_1 (JR/fget @l_quoteRequestData :BUDGET)))
        (JR/invoke this :jm_setTimeFrame_1 (JR/invoke @l_request :jm_getParameter_1 (JR/fget @l_quoteRequestData :TIMEFRAME)))
        (JR/invoke this :jm_setComments_1 (JR/invoke @l_request :jm_getParameter_1 (JR/fget @l_quoteRequestData :COMMENTS)))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPER))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Created with: ") (JR/s (JR/invoke this :jm_toHashMap_0))) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR)))))
  this)

(defn jnew_2 [p_userName p_request ]
  (let [o (JR/alloc 'QuoteRequest)] (jinit_2 o p_userName p_request) o))

    
(defn jinit_1 [this p_hashMap]
  (let [ l_hashMap (volatile! p_hashMap) l_quoteRequestData (volatile! nil)]
    nil (jinitfields this)
        (vreset! l_quoteRequestData (JR/scall 'QuoteRequestData :jm_getInstance_0))
        (JR/fset this :id (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_quoteRequestData :ID)))
        (JR/invoke this :jm_setUserName_1 (JR/invoke @l_hashMap :jm_get_1 (JR/sget 'UserData "USERNAME")))
        (JR/invoke this :jm_setProjectInfo_1 (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_quoteRequestData :PROJECT_INFO)))
        (JR/invoke this :jm_setUserComments_1 (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_quoteRequestData :CUSTOMER_COMMENTS)))
        (JR/invoke this :jm_setBudget_1 (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_quoteRequestData :BUDGET)))
        (JR/invoke this :jm_setTimeFrame_1 (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_quoteRequestData :TIMEFRAME)))
        (JR/invoke this :jm_setComments_1 (JR/invoke @l_hashMap :jm_get_1 (JR/fget @l_quoteRequestData :COMMENTS)))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPER))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Created with: ") (JR/s (JR/invoke this :jm_toHashMap_0))) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR)))))
  this)

(defn jnew_1 [p_hashMap ]
  (let [o (JR/alloc 'QuoteRequest)] (jinit_1 o p_hashMap) o))

    
(defn jm_isValid_0 [this]
  (let [ l_valid (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_valid true)
            (if (or (or (nil? (JR/fget this :userName)) (< (JR/slength (JR/fget this :userName)) 4)) (> (JR/slength (JR/fget this :userName)) 250))
                (do
                (vreset! l_valid false)))
            (if (or (or (nil? (JR/fget this :projectInfo)) (< (JR/slength (JR/fget this :projectInfo)) 0)) (> (JR/slength (JR/fget this :projectInfo)) (JR/sget 'AbSqlData "MAXBLOB")))
                (do
                (vreset! l_valid false)))
            (if (or (or (nil? (JR/fget this :userComments)) (< (JR/slength (JR/fget this :userComments)) 0)) (> (JR/slength (JR/fget this :userComments)) (JR/sget 'AbSqlData "MAXBLOB")))
                (do
                (vreset! l_valid false)))
            (if (or (or (nil? (JR/fget this :budget)) (< (JR/slength (JR/fget this :budget)) 0)) (> (JR/slength (JR/fget this :budget)) (JR/sget 'AbSqlData "MAXBLOB")))
                (do
                (vreset! l_valid false)))
            (if (or (or (nil? (JR/fget this :timeFrame)) (< (JR/slength (JR/fget this :timeFrame)) 0)) (> (JR/slength (JR/fget this :timeFrame)) (JR/sget 'AbSqlData "MAXBLOB")))
                (do
                (vreset! l_valid false)))
            (if (or (or (nil? (JR/fget this :comments)) (< (JR/slength (JR/fget this :comments)) 0)) (> (JR/slength (JR/fget this :comments)) (JR/sget 'AbSqlData "MAXBLOB")))
                (do
                (vreset! l_valid false)))
            (JR/jreturn @l_valid))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Failed to validate form" this (JR/fget (JR/fget this :commonStrings) :IS_VALID) @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_validationInfo_0 [this]
  (let [ l_stringBuffer (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (if (or (or (nil? (JR/fget this :userName)) (< (JR/slength (JR/fget this :userName)) 4)) (> (JR/slength (JR/fget this :userName)) 250))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 "Please enter a User Name with more than 4 characters.<br>")))
            (if (or (or (nil? (JR/fget this :projectInfo)) (< (JR/slength (JR/fget this :projectInfo)) 0)) (> (JR/slength (JR/fget this :projectInfo)) (JR/sget 'AbSqlData "MAXBLOB")))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s "Please enter Project Info with less than ") (JR/s (JR/sget 'AbSqlData "MAXBLOB")))) (JR/s " characters.<br>")))))
            (if (or (or (nil? (JR/fget this :userComments)) (< (JR/slength (JR/fget this :userComments)) 0)) (> (JR/slength (JR/fget this :userComments)) (JR/sget 'AbSqlData "MAXBLOB")))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s "Please enter User Comments with less than ") (JR/s (JR/sget 'AbSqlData "MAXBLOB")))) (JR/s " characters.<br>")))))
            (if (or (or (nil? (JR/fget this :budget)) (< (JR/slength (JR/fget this :budget)) 0)) (> (JR/slength (JR/fget this :budget)) (JR/sget 'AbSqlData "MAXBLOB")))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s "Please enter Budget with less than ") (JR/s (JR/sget 'AbSqlData "MAXBLOB")))) (JR/s " characters.<br>")))))
            (if (or (or (nil? (JR/fget this :timeFrame)) (< (JR/slength (JR/fget this :timeFrame)) 0)) (> (JR/slength (JR/fget this :timeFrame)) (JR/sget 'AbSqlData "MAXBLOB")))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s "Please enter time frame with less than ") (JR/s (JR/sget 'AbSqlData "MAXBLOB")))) (JR/s " characters.<br>")))))
            (if (or (or (nil? (JR/fget this :comments)) (< (JR/slength (JR/fget this :comments)) 0)) (> (JR/slength (JR/fget this :comments)) (JR/sget 'AbSqlData "MAXBLOB")))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s "Please enter comments with less than ") (JR/s (JR/sget 'AbSqlData "MAXBLOB")))) (JR/s " characters.<br>")))))
            (JR/jreturn (JR/to-string-of @l_stringBuffer)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Failed to generate validation error info" this "validationInfo()" @l_e)))
            (JR/jreturn "Error Validating Form")) :else (throw jt))))))))

    
(defn jm_toVector_0 [this]
  (let [ l_values (volatile! nil) l_calendar (volatile! nil) l_time (volatile! nil)]
        (vreset! l_values (BasicArrayListD/jnew_0))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :id))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :userName))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :projectInfo))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :userComments))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :budget))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :timeFrame))
        (JR/invoke @l_values :jm_add_1 (JR/fget this :comments))
        (vreset! l_calendar (java.util.Calendar/getInstance))
        (vreset! l_time (JR/new-string (JR/to-string-of (long (JR/invoke @l_calendar :jm_getTimeInMillis_0)))))
        (JR/invoke @l_values :jm_add_1 @l_time)
        (JR/invoke @l_values :jm_add_1 @l_time)
        @l_values))

    
(defn jm_toHashMap_0 [this]
  (let [ l_quoteRequestData (volatile! nil) l_values (volatile! nil) l_calendar (volatile! nil) l_time (volatile! nil)]
        (vreset! l_quoteRequestData (JR/scall 'QuoteRequestData :jm_getInstance_0))
        (vreset! l_values (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'UserData "USERNAME") (JR/fget this :userName))
        (JR/invoke @l_values :jm_put_2 (JR/fget @l_quoteRequestData :PROJECT_INFO) (JR/fget this :projectInfo))
        (JR/invoke @l_values :jm_put_2 (JR/fget @l_quoteRequestData :CUSTOMER_COMMENTS) (JR/fget this :userComments))
        (JR/invoke @l_values :jm_put_2 (JR/fget @l_quoteRequestData :BUDGET) (JR/fget this :budget))
        (JR/invoke @l_values :jm_put_2 (JR/fget @l_quoteRequestData :TIMEFRAME) (JR/fget this :timeFrame))
        (JR/invoke @l_values :jm_put_2 (JR/fget @l_quoteRequestData :COMMENTS) (JR/fget this :comments))
        (vreset! l_calendar (java.util.Calendar/getInstance))
        (vreset! l_time (JR/new-string (JR/to-string-of (long (JR/invoke @l_calendar :jm_getTimeInMillis_0)))))
        (JR/invoke @l_values :jm_put_2 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :LASTMODIFIED) @l_time)
        @l_values))

    
(defn jm_setUserName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :userName @l_value)))
(JR/signature 'QuoteRequest :jm_setUserName_1 "Ljava/lang/String;" 'jm_setUserName_1)

    
(defn jm_setProjectInfo_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :projectInfo @l_value)))
(JR/signature 'QuoteRequest :jm_setProjectInfo_1 "Ljava/lang/String;" 'jm_setProjectInfo_1)

    
(defn jm_setUserComments_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :userComments @l_value)))
(JR/signature 'QuoteRequest :jm_setUserComments_1 "Ljava/lang/String;" 'jm_setUserComments_1)

    
(defn jm_setBudget_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :budget @l_value)))
(JR/signature 'QuoteRequest :jm_setBudget_1 "Ljava/lang/String;" 'jm_setBudget_1)

    
(defn jm_setTimeFrame_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :timeFrame @l_value)))
(JR/signature 'QuoteRequest :jm_setTimeFrame_1 "Ljava/lang/String;" 'jm_setTimeFrame_1)

    
(defn jm_setComments_1 [this p_value]
  (let [ l_value (volatile! p_value) l_stringUtil (volatile! nil)]
        (JR/fset this :comments @l_value)
        (vreset! l_stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
        (if (nil? (JR/fget this :comments))
            (do
            (JR/fset this :comments (JR/fget @l_stringUtil :EMPTY_STRING))))))
(JR/signature 'QuoteRequest :jm_setComments_1 "Ljava/lang/String;" 'jm_setComments_1)

    
(defn jm_getUserName_0 [this]
  (let []
        (JR/fget this :userName)))

    
(defn jm_getProjectInfo_0 [this]
  (let []
        (JR/fget this :projectInfo)))

    
(defn jm_getUserComments_0 [this]
  (let []
        (JR/fget this :userComments)))

    
(defn jm_getBudget_0 [this]
  (let []
        (JR/fget this :budget)))

    
(defn jm_getTimeFrame_0 [this]
  (let []
        (JR/fget this :timeFrame)))

    
(defn jm_getComments_0 [this]
  (let []
        (JR/fget this :comments)))



