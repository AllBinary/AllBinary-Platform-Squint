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
;; package org.allbinary.business.user.commerce.inventory.item

(ns BasicItemValidation (:require-macros [JR]))

(JR/register 'BasicItemValidation 'Validation '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :MAXWEIGHT 0)
  (JR/fdefault this :MAXPRICE 0)
  (JR/fdefault this :itemInterface nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :MAXWEIGHT 14)
    (JR/fset this :MAXPRICE 14)
  this)

    
(defn jinit_1 [this p_itemInterface]
  (let [ l_itemInterface (volatile! p_itemInterface)]
    (Validation/jinit_0 this) (jinitfields this)
        (JR/fset this :itemInterface @l_itemInterface))
  this)

(defn jnew_1 [p_itemInterface ]
  (let [o (JR/alloc 'BasicItemValidation)] (jinit_1 o p_itemInterface) o))

    
(defn jm_isValid_0 [this]
  (let [ l_stringValidationUtil (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (if (or (or (nil? (JR/invoke (JR/fget this :itemInterface) :jm_getId_0)) (< (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getId_0) :jm_length_0) 1)) (> (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getId_0) :jm_length_0) (JR/sget 'AbSqlData "MAXNUM")))
                (do
                (JR/jreturn false)))
            (vreset! l_stringValidationUtil (JR/scall 'StringValidationUtil :jm_getInstance_0))
            (if (and (some? (JR/invoke (JR/fget this :itemInterface) :jm_getId_0)) (not (JR/invoke @l_stringValidationUtil :jm_isNumber_1 (JR/invoke (JR/fget this :itemInterface) :jm_getId_0))))
                (do
                (JR/jreturn false)))
            (if (or (or (nil? (JR/invoke (JR/fget this :itemInterface) :jm_getNumber_0)) (< (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getNumber_0) :jm_length_0) 1)) (> (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getNumber_0) :jm_length_0) (JR/sget 'AbSqlData "MAXNUM")))
                (do
                (JR/jreturn false)))
            (if (and (some? (JR/invoke (JR/fget this :itemInterface) :jm_getNumber_0)) (not (JR/invoke @l_stringValidationUtil :jm_isNumber_1 (JR/invoke (JR/fget this :itemInterface) :jm_getNumber_0))))
                (do
                (JR/jreturn false)))
            (if (or (or (nil? (JR/invoke (JR/fget this :itemInterface) :jm_getInBaskets_0)) (< (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getInBaskets_0) :jm_length_0) 1)) (> (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getInBaskets_0) :jm_length_0) (JR/sget 'AbSqlData "MAXNUM")))
                (do
                (JR/jreturn false)))
            (if (and (some? (JR/invoke (JR/fget this :itemInterface) :jm_getInBaskets_0)) (not (JR/invoke @l_stringValidationUtil :jm_isNumber_1 (JR/invoke (JR/fget this :itemInterface) :jm_getInBaskets_0))))
                (do
                (JR/jreturn false)))
            (if (or (or (nil? (JR/invoke (JR/fget this :itemInterface) :jm_getWeight_0)) (< (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getWeight_0) :jm_length_0) 1)) (> (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getWeight_0) :jm_length_0) (JR/fget this :MAXWEIGHT)))
                (do
                (JR/jreturn false)))
            (if (and (some? (JR/invoke (JR/fget this :itemInterface) :jm_getWeight_0)) (not (JR/invoke @l_stringValidationUtil :jm_isNumber_1 (JR/invoke (JR/fget this :itemInterface) :jm_getWeight_0))))
                (do
                (JR/jreturn false)))
            (if (or (or (nil? (JR/invoke (JR/fget this :itemInterface) :jm_getEnabled_0)) (< (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getEnabled_0) :jm_length_0) 1)) (> (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getEnabled_0) :jm_length_0) (JR/sget 'AbSqlData "MAXSTRING")))
                (do
                (JR/jreturn false)))
            (if (or (or (nil? (JR/invoke (JR/fget this :itemInterface) :jm_getNewOrUsed_0)) (< (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getNewOrUsed_0) :jm_length_0) 1)) (> (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getNewOrUsed_0) :jm_length_0) (JR/sget 'AbSqlData "MAXSTRING")))
                (do
                (JR/jreturn false)))
            (if (or (or (nil? (JR/invoke (JR/fget this :itemInterface) :jm_getSummary_0)) (< (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getSummary_0) :jm_length_0) 1)) (> (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getSummary_0) :jm_length_0) (JR/sget 'AbSqlData "MAXSTRING")))
                (do
                (JR/jreturn false)))
            (if (or (or (nil? (JR/invoke (JR/fget this :itemInterface) :jm_getDescription_0)) (< (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getDescription_0) :jm_length_0) 1)) (> (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getDescription_0) :jm_length_0) (JR/sget 'AbSqlData "MAXBLOB")))
                (do
                (JR/jreturn false)))
            (if (or (or (nil? (JR/invoke (JR/fget this :itemInterface) :jm_getKeywords_0)) (< (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getKeywords_0) :jm_length_0) 1)) (> (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getKeywords_0) :jm_length_0) (JR/sget 'AbSqlData "MAXSTRING")))
                (do
                (JR/jreturn false)))
            (if (or (or (nil? (JR/invoke (JR/fget this :itemInterface) :jm_getCategory_0)) (< (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getCategory_0) :jm_length_0) 1)) (> (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getCategory_0) :jm_length_0) (JR/sget 'AbSqlData "MAXSTRING")))
                (do
                (JR/jreturn false)))
            (if (or (or (nil? (JR/invoke (JR/fget this :itemInterface) :jm_getType_0)) (< (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getType_0) :jm_length_0) 1)) (> (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getType_0) :jm_length_0) (JR/sget 'AbSqlData "MAXSTRING")))
                (do
                (JR/jreturn false)))
            (if (or (nil? (JR/invoke (JR/fget this :itemInterface) :jm_getPrice_0)) (not (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getPrice_0) :jm_isValid_0)))
                (do
                (JR/jreturn false)))
            (if (or (or (nil? (JR/invoke (JR/fget this :itemInterface) :jm_getCustoms_0)) (< (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getCustoms_0) :jm_length_0) 1)) (> (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getCustoms_0) :jm_length_0) (JR/sget 'AbSqlData "MAXNUM")))
                (do
                (JR/jreturn false)))
            (if (or (or (nil? (JR/invoke (JR/fget this :itemInterface) :jm_getDownloads_0)) (< (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getDownloads_0) :jm_length_0) 1)) (> (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getDownloads_0) :jm_length_0) (JR/sget 'AbSqlData "MAXNUM")))
                (do
                (JR/jreturn false)))
            (if (or (or (nil? (JR/invoke (JR/fget this :itemInterface) :jm_getGroups_0)) (< (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getGroups_0) :jm_length_0) 1)) (> (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getGroups_0) :jm_length_0) (JR/sget 'AbSqlData "MAXNUM")))
                (do
                (JR/jreturn false)))
            (if (or (or (nil? (JR/invoke (JR/fget this :itemInterface) :jm_getOptions_0)) (< (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getOptions_0) :jm_length_0) 1)) (> (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getOptions_0) :jm_length_0) (JR/sget 'AbSqlData "MAXNUM")))
                (do
                (JR/jreturn false)))
            (if (or (or (nil? (JR/invoke (JR/fget this :itemInterface) :jm_getPermissions_0)) (< (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getPermissions_0) :jm_length_0) 1)) (> (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getPermissions_0) :jm_length_0) (JR/sget 'AbSqlData "MAXNUM")))
                (do
                (JR/jreturn false)))
            (if (or (or (nil? (JR/invoke (JR/fget this :itemInterface) :jm_getSpecials_0)) (< (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getSpecials_0) :jm_length_0) 1)) (> (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getSpecials_0) :jm_length_0) (JR/sget 'AbSqlData "MAXNUM")))
                (do
                (JR/jreturn false)))
            (JR/jreturn true))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Failed to validate form" this (JR/fget (JR/fget this :commonStrings) :IS_VALID) @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_validationInfo_0 [this]
  (let [ l_stringBuffer (volatile! nil) l_stringValidationUtil (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (if (or (or (nil? (JR/invoke (JR/fget this :itemInterface) :jm_getId_0)) (< (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getId_0) :jm_length_0) 1)) (> (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getId_0) :jm_length_0) (JR/sget 'AbSqlData "MAXNUM")))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s "Id is invalid. Must be number < ") (JR/s (JR/sget 'AbSqlData "MAXNUM")))) (JR/s " and > 0 digits.<br />")))))
            (vreset! l_stringValidationUtil (JR/scall 'StringValidationUtil :jm_getInstance_0))
            (if (and (some? (JR/invoke (JR/fget this :itemInterface) :jm_getId_0)) (not (JR/invoke @l_stringValidationUtil :jm_isNumber_1 (JR/invoke (JR/fget this :itemInterface) :jm_getId_0))))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 "Id is invalid. Must be > 0.<br />")))
            (if (or (or (nil? (JR/invoke (JR/fget this :itemInterface) :jm_getNumber_0)) (< (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getNumber_0) :jm_length_0) 1)) (> (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getNumber_0) :jm_length_0) (JR/sget 'AbSqlData "MAXNUM")))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s "Number of items is invalid. Must be number < ") (JR/s (JR/sget 'AbSqlData "MAXNUM")))) (JR/s " and > 0 digits.<br />")))))
            (if (and (some? (JR/invoke (JR/fget this :itemInterface) :jm_getNumber_0)) (not (JR/invoke @l_stringValidationUtil :jm_isNumber_1 (JR/invoke (JR/fget this :itemInterface) :jm_getNumber_0))))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 "Number of items value is not a valid number.<br />")))
            (if (or (or (nil? (JR/invoke (JR/fget this :itemInterface) :jm_getInBaskets_0)) (< (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getInBaskets_0) :jm_length_0) 1)) (> (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getInBaskets_0) :jm_length_0) (JR/sget 'AbSqlData "MAXNUM")))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s "Number in baskets is invalid. Must be < ") (JR/s (JR/sget 'AbSqlData "MAXNUM")))) (JR/s " and > 0 digits.<br />")))))
            (if (and (some? (JR/invoke (JR/fget this :itemInterface) :jm_getInBaskets_0)) (not (JR/invoke @l_stringValidationUtil :jm_isNumber_1 (JR/invoke (JR/fget this :itemInterface) :jm_getInBaskets_0))))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 "In Baskets value is not a valid number.<br />")))
            (if (or (or (nil? (JR/invoke (JR/fget this :itemInterface) :jm_getWeight_0)) (< (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getWeight_0) :jm_length_0) 1)) (> (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getWeight_0) :jm_length_0) (JR/fget this :MAXWEIGHT)))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s "Weight value is invalid. Must be < ") (JR/s (JR/fget this :MAXWEIGHT)))) (JR/s " and > 0 digits.<br />")))))
            (if (and (some? (JR/invoke (JR/fget this :itemInterface) :jm_getWeight_0)) (not (JR/invoke @l_stringValidationUtil :jm_isNumber_1 (JR/invoke (JR/fget this :itemInterface) :jm_getWeight_0))))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 "Weight value is not a valid number.<br />")))
            (if (or (or (nil? (JR/invoke (JR/fget this :itemInterface) :jm_getEnabled_0)) (< (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getEnabled_0) :jm_length_0) 1)) (> (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getEnabled_0) :jm_length_0) (JR/sget 'AbSqlData "MAXSTRING")))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s "For Sale value is invalid. Must be < ") (JR/s (JR/sget 'AbSqlData "MAXSTRING")))) (JR/s " and > 0 characters long.<br />")))))
            (if (or (or (nil? (JR/invoke (JR/fget this :itemInterface) :jm_getNewOrUsed_0)) (< (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getNewOrUsed_0) :jm_length_0) 1)) (> (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getNewOrUsed_0) :jm_length_0) (JR/sget 'AbSqlData "MAXSTRING")))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s "New Or Used value is invalid. Must be < ") (JR/s (JR/sget 'AbSqlData "MAXSTRING")))) (JR/s " and > 0 characters long.<br />")))))
            (if (or (or (nil? (JR/invoke (JR/fget this :itemInterface) :jm_getSummary_0)) (< (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getSummary_0) :jm_length_0) 1)) (> (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getSummary_0) :jm_length_0) (JR/sget 'AbSqlData "MAXSTRING")))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s "Summary value is invalid. Must be < ") (JR/s (JR/sget 'AbSqlData "MAXSTRING")))) (JR/s " and > 0 characters long.<br />")))))
            (if (or (or (nil? (JR/invoke (JR/fget this :itemInterface) :jm_getDescription_0)) (< (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getDescription_0) :jm_length_0) 1)) (> (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getDescription_0) :jm_length_0) (JR/sget 'AbSqlData "MAXBLOB")))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s "Description value is invalid. Must be < ") (JR/s (JR/sget 'AbSqlData "MAXBLOB")))) (JR/s " and > 0 characters long.<br />")))))
            (if (or (or (nil? (JR/invoke (JR/fget this :itemInterface) :jm_getKeywords_0)) (< (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getKeywords_0) :jm_length_0) 1)) (> (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getKeywords_0) :jm_length_0) (JR/sget 'AbSqlData "MAXSTRING")))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s "Keywords value is invalid. Must be < ") (JR/s (JR/sget 'AbSqlData "MAXSTRING")))) (JR/s " and > 0 characters long.<br />")))))
            (if (or (or (nil? (JR/invoke (JR/fget this :itemInterface) :jm_getCategory_0)) (< (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getCategory_0) :jm_length_0) 1)) (> (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getCategory_0) :jm_length_0) (JR/sget 'AbSqlData "MAXSTRING")))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s "Category value is invalid. Must be < ") (JR/s (JR/sget 'AbSqlData "MAXSTRING")))) (JR/s " and > 0 characters long.<br />")))))
            (if (or (or (nil? (JR/invoke (JR/fget this :itemInterface) :jm_getType_0)) (< (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getType_0) :jm_length_0) 1)) (> (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getType_0) :jm_length_0) (JR/sget 'AbSqlData "MAXSTRING")))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s "Type value is invalid. Must be < ") (JR/s (JR/sget 'AbSqlData "MAXSTRING")))) (JR/s " and > 0 characters long.<br />")))))
            (if (or (nil? (JR/invoke (JR/fget this :itemInterface) :jm_getPrice_0)) (not (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getPrice_0) :jm_isValid_0)))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s "Price value is invalid. Must be < ") (JR/s (JR/fget this :MAXPRICE)))) (JR/s " and > 0 in length.<br />")))))
            (if (or (or (nil? (JR/invoke (JR/fget this :itemInterface) :jm_getCustoms_0)) (< (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getCustoms_0) :jm_length_0) 1)) (> (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getCustoms_0) :jm_length_0) (JR/sget 'AbSqlData "MAXNUM")))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s "Custom items value is invalid. Must be number < ") (JR/s (JR/sget 'AbSqlData "MAXNUM")))) (JR/s " and > 0 digits.<br />")))))
            (if (or (or (nil? (JR/invoke (JR/fget this :itemInterface) :jm_getDownloads_0)) (< (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getDownloads_0) :jm_length_0) 1)) (> (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getDownloads_0) :jm_length_0) (JR/sget 'AbSqlData "MAXNUM")))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s "Downloadable item value is invalid. Must be number < ") (JR/s (JR/sget 'AbSqlData "MAXNUM")))) (JR/s " and > 0 digits.<br />")))))
            (if (or (or (nil? (JR/invoke (JR/fget this :itemInterface) :jm_getGroups_0)) (< (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getGroups_0) :jm_length_0) 1)) (> (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getGroups_0) :jm_length_0) (JR/sget 'AbSqlData "MAXNUM")))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s "Group item value is invalid. Must be number < ") (JR/s (JR/sget 'AbSqlData "MAXNUM")))) (JR/s " and > 0 digits.<br />")))))
            (if (or (or (nil? (JR/invoke (JR/fget this :itemInterface) :jm_getOptions_0)) (< (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getOptions_0) :jm_length_0) 1)) (> (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getOptions_0) :jm_length_0) (JR/sget 'AbSqlData "MAXNUM")))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s "Option item value is invalid. Must be number < ") (JR/s (JR/sget 'AbSqlData "MAXNUM")))) (JR/s " and > 0 digits.<br />")))))
            (if (or (or (nil? (JR/invoke (JR/fget this :itemInterface) :jm_getPermissions_0)) (< (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getPermissions_0) :jm_length_0) 1)) (> (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getPermissions_0) :jm_length_0) (JR/sget 'AbSqlData "MAXNUM")))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s "Permission item value is invalid. Must be number < ") (JR/s (JR/sget 'AbSqlData "MAXNUM")))) (JR/s " and > 0 digits.<br />")))))
            (if (or (or (nil? (JR/invoke (JR/fget this :itemInterface) :jm_getSpecials_0)) (< (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getSpecials_0) :jm_length_0) 1)) (> (JR/invoke (JR/invoke (JR/fget this :itemInterface) :jm_getSpecials_0) :jm_length_0) (JR/sget 'AbSqlData "MAXNUM")))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s "Special item value is invalid. Must be number < ") (JR/s (JR/sget 'AbSqlData "MAXNUM")))) (JR/s " and > 0 digits.<br />")))))
            (JR/jreturn (JR/to-string-of @l_stringBuffer)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Failed to generate validation error info" this "validationInfo()" @l_e)))
            (JR/jreturn "Error Validating Form")) :else (throw jt))))))))

    
(defn jm_toValidationInfoDoc_0 [this]
  (let []
        nil))

    
(defn jm_toValidationInfoNode_1 [this p_document]
  (let [ l_document (volatile! p_document)]
        nil))
(JR/signature 'BasicItemValidation :jm_toValidationInfoNode_1 "Lorg/w3c/dom/Document;" 'jm_toValidationInfoNode_1)



